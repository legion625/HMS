package hms.web.control.zk.mobile.account;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.stream.Collectors;

import org.slf4j.event.Level;
import org.zkoss.zk.ui.Component;
import org.zkoss.zk.ui.event.Event;
import org.zkoss.zk.ui.event.Events;
import org.zkoss.zk.ui.select.SelectorComposer;
import org.zkoss.zk.ui.select.annotation.Listen;
import org.zkoss.zk.ui.select.annotation.Wire;
import org.zkoss.zul.Button;
import org.zkoss.zul.Combobox;
import org.zkoss.zul.Div;
import org.zkoss.zul.Include;
import org.zkoss.zul.Label;
import org.zkoss.zul.Span;
import org.zkoss.zul.Textbox;
import org.zkoss.zul.Vlayout;

import hms.account.bpu.AcntBpuType;
import hms.account.bpu.CnspBpuDel;
import hms.util.ZKUtil;
import hms.web.control.zk.common.SwipeDivComposer;
import hms.web.zk.HmsMessageBox;
import hms.web.zk.HmsNotification;
import hms_kernel.account.AccountService;
import hms_kernel.account.Consumption;
import hms_kernel.account.ConsumptionSearchParam;
import hms_kernel.account.DirectionEnum;
import hms_kernel.account.PaymentTypeEnum;
import hms_kernel.account.TypeCategoryEnum;
import hms_kernel.account.TypeEnum;
import legion.BusinessServiceFactory;
import legion.biz.BpuFacade;
import legion.util.DataFO;
import legion.util.LogUtil;
import legion.util.NumberFormatUtil;
import legion.web.zk.ZkUtil;

/**
 * 手機版消費查詢：期間、消費說明、類型目錄、付款方式、流向篩選(按「查詢」才查)；
 * 結果以摘要及依日期分組的卡片呈現，卡片左滑可複製、刪除。
 */
public class CnspBrowseComposer extends SelectorComposer<Component> {

	private final static String SRC = "/mobile/account/cnspBrowse.zul";

	public static CnspBrowseComposer of(Include _icd) {
		return ZkUtil.of(_icd, SRC, "divCnspBrowse");
	}

	private final static String[] WEEKDAYS = { "一", "二", "三", "四", "五", "六", "日" };

	@Wire
	private Button btnToday, btnLast3Days, btnLastWeek, btnLastMonth, btnAllPeriod;
	@Wire
	private Textbox txbDesp;
	@Wire
	private Button btnFilter;
	@Wire
	private Div divFilter;
	@Wire
	private Combobox cbbTypeCate, cbbPmType, cbbDirection;
	@Wire
	private Label lbSumOut, lbSumIn, lbCount;
	@Wire
	private Vlayout vlyList;

	/** 目前選的期間按鈕 */
	private Button btnPeriod;

	/** 上次按「查詢」時的條件；刪除後以此重新整理，不會帶入還沒按查詢的條件。 */
	private ConsumptionSearchParam searchedParam;

	/** 點選卡片上的「複製」時的處理，由外層頁面指定(例如帶到新增畫面)。 */
	private Consumer<Consumption> copyHandler;

	public void setCopyHandler(Consumer<Consumption> copyHandler) {
		this.copyHandler = copyHandler;
	}

	// -------------------------------------------------------------------------------
	@Override
	public void doAfterCompose(Component comp) {
		try {
			super.doAfterCompose(comp);
			ZKUtil.configureConsumptionTypeCategory(cbbTypeCate, true);
			ZkUtil.initCbb(cbbPmType, PaymentTypeEnum.values(false), true);
			ZkUtil.initCbb(cbbDirection, DirectionEnum.values(false), true);
		} catch (Throwable e) {
			LogUtil.log(e, Level.ERROR);
		}
	}

	// -------------------------------------------------------------------------------
	// 期間、消費說明、篩選條件改變時都不查詢，只有按「查詢」才查。

	@Listen(Events.ON_CLICK + "=#btnToday, #btnLast3Days, #btnLastWeek, #btnLastMonth, #btnAllPeriod")
	public void btnPeriod_clicked(Event _e) {
		selectPeriod((Button) _e.getTarget());
	}

	private void selectPeriod(Button _btn) {
		for (Button btn : new Button[] { btnToday, btnLast3Days, btnLastWeek, btnLastMonth, btnAllPeriod })
			btn.setSclass(btn == _btn ? "mcb-chip mcb-on" : "mcb-chip");
		btnPeriod = _btn;
	}

	@Listen(Events.ON_CLICK + "=#btnFilter")
	public void btnFilter_clicked() {
		divFilter.setVisible(!divFilter.isVisible());
	}

	@Listen(Events.ON_SELECT + "=#cbbTypeCate, #cbbPmType, #cbbDirection")
	public void cbbFilter_selected() {
		updateFilterBadge();
	}

	@Listen(Events.ON_CLICK + "=#btnClearFilter")
	public void btnClearFilter_clicked() {
		cbbTypeCate.setSelectedItem(null);
		cbbPmType.setSelectedItem(null);
		cbbDirection.setSelectedItem(null);
		updateFilterBadge();
	}

	/** 篩選鈕顯示目前選了幾個篩選條件 */
	private void updateFilterBadge() {
		int count = 0;
		for (Combobox cbb : new Combobox[] { cbbTypeCate, cbbPmType, cbbDirection })
			if (selectedValue(cbb) != null)
				count++;
		btnFilter.setLabel(count > 0 ? String.valueOf(count) : "");
		btnFilter.setSclass(count > 0 ? "mcb-filter-btn mcb-on" : "mcb-filter-btn");
	}

	// -------------------------------------------------------------------------------
	public void defaultSearch() {
		selectPeriod(btnToday);
		btnSearch_clicked();
	}

	@Listen(Events.ON_CLICK + "=#btnSearch")
	public void btnSearch_clicked() {
		searchedParam = buildSearchParam();
		search(searchedParam);
	}

	private ConsumptionSearchParam buildSearchParam() {
		AccountService acntService = BusinessServiceFactory.getInstance().getService(AccountService.class);
		ConsumptionSearchParam param = new ConsumptionSearchParam();

		// 期間
		LocalDate nowDate = LocalDate.now();
		if (btnPeriod == btnToday)
			param.setConsumptionDateStart(nowDate);
		else if (btnPeriod == btnLast3Days)
			param.setConsumptionDateStart(nowDate.minusDays(3));
		else if (btnPeriod == btnLastWeek)
			param.setConsumptionDateStart(nowDate.minusWeeks(1));
		else if (btnPeriod == btnLastMonth)
			param.setConsumptionDateStart(nowDate.minusMonths(1));
		// 不限：不設定

		// 消費說明
		String desp = txbDesp.getValue();
		if (!DataFO.isEmptyString(desp))
			param.setDescription("%" + desp.trim() + "%");

		// 篩選條件
		TypeCategoryEnum typeCate = selectedValue(cbbTypeCate);
		if (typeCate != null) {
			List<TypeEnum> typeList = new ArrayList<>();
			for (TypeEnum type : acntService.getTypes(typeCate, false))
				typeList.add(type);
			param.setTypeList(typeList);
		}
		PaymentTypeEnum pmType = selectedValue(cbbPmType);
		if (pmType != null) {
			List<PaymentTypeEnum> list = new ArrayList<>();
			list.add(pmType);
			param.setPaymentTypeList(list);
		}
		DirectionEnum direction = selectedValue(cbbDirection);
		if (direction != null)
			param.setDirection(direction);

		return param;
	}

	private void search(ConsumptionSearchParam _param) {
		AccountService acntService = BusinessServiceFactory.getInstance().getService(AccountService.class);
		List<Consumption> cnspList = acntService.searchConsumptions(_param, false).stream()
				.sorted(Comparator.comparing(Consumption::getDate).thenComparing(Consumption::getObjectCreateTime).reversed())
				.collect(Collectors.toList());
		render(cnspList);
	}

	private static <T> T selectedValue(Combobox _cbb) {
		return _cbb.getSelectedItem() == null ? null : _cbb.getSelectedItem().getValue();
	}

	// -------------------------------------------------------------------------------
	private void render(List<Consumption> _cnspList) {
		vlyList.getChildren().clear();

		// 摘要
		int sumOut = 0, sumIn = 0;
		for (Consumption cnsp : _cnspList) {
			if (DirectionEnum.OUT == cnsp.getDirection())
				sumOut += cnsp.getAmount();
			else if (isIn(cnsp.getDirection()))
				sumIn += cnsp.getAmount();
		}
		lbSumOut.setValue("$" + NumberFormatUtil.getIntegerString(sumOut));
		// 收入以負數表示，與卡片一致
		lbSumIn.setValue((sumIn > 0 ? "-" : "") + "$" + NumberFormatUtil.getIntegerString(sumIn));
		lbCount.setValue(String.valueOf(_cnspList.size()));

		if (_cnspList.isEmpty()) {
			Div empty = new Div();
			empty.setSclass("mcb-empty");
			Span icon = new Span();
			icon.setSclass("fas fa-list-alt");
			empty.appendChild(icon);
			empty.appendChild(new Label("這段期間沒有符合的消費"));
			vlyList.appendChild(empty);
			return;
		}

		// 依日期分組(清單已由新到舊排序)
		Map<LocalDate, List<Consumption>> byDate = _cnspList.stream()
				.collect(Collectors.groupingBy(Consumption::getDate, LinkedHashMap::new, Collectors.toList()));
		byDate.forEach((date, list) -> {
			vlyList.appendChild(dayHeader(date, list));
			Div group = new Div();
			group.setSclass("mcb-group");
			for (Consumption cnsp : list)
				group.appendChild(card(cnsp));
			vlyList.appendChild(group);
		});

		vlyList.appendChild(label("← 卡片向左滑可複製或刪除", "mcb-hint"));
	}

	private Div dayHeader(LocalDate _date, List<Consumption> _list) {
		Div header = new Div();
		header.setSclass("mcb-day");

		Div left = new Div();
		// 不是今年的日期才顯示年份(「不限」時會跨年)
		LocalDate today = LocalDate.now();
		String md = _date.getMonthValue() + "/" + _date.getDayOfMonth();
		if (_date.getYear() != today.getYear())
			md = _date.getYear() + "/" + md;
		left.appendChild(label(md + " 週" + WEEKDAYS[_date.getDayOfWeek().getValue() - 1], "mcb-day-date"));
		if (_date.equals(today))
			left.appendChild(label("今天", "mcb-day-tag"));
		else if (_date.equals(today.minusDays(1)))
			left.appendChild(label("昨天", "mcb-day-tag"));
		header.appendChild(left);

		int dayOut = _list.stream().filter(c -> DirectionEnum.OUT == c.getDirection()).mapToInt(Consumption::getAmount).sum();
		header.appendChild(label(dayOut > 0 ? "支出 $" + NumberFormatUtil.getIntegerString(dayOut) : "", "mcb-day-sum"));
		return header;
	}

	private Include card(Consumption _cnsp) {
		// 滑動容器：卡片放在 divContent，左滑後顯示右側按鈕
		Include icd = new Include();
		SwipeDivComposer swipe = SwipeDivComposer.of(icd);

		Div card = new Div();
		card.setSclass("mcb-card");

		// 類型目錄圖示
		TypeCategoryEnum cate = _cnsp.getType().getCategory();
		Div icon = new Div();
		icon.setSclass("mcb-icon " + cateSclass(cate));
		Span fa = new Span();
		fa.setSclass(cateIcon(cate));
		icon.appendChild(fa);
		card.appendChild(icon);

		// 說明、類型與付款方式
		Div main = new Div();
		main.setSclass("mcb-main");
		main.appendChild(label(_cnsp.getDescription(), "mcb-desp"));
		main.appendChild(label(cate.getTitle() + "・" + _cnsp.getType().getName() + "  ·  " + _cnsp.getPaymentType().getName(),
				"mcb-meta"));
		card.appendChild(main);

		// 金額(記帳觀點)：支出為正數，入帳為負數；非支出時另外標示流向
		DirectionEnum direction = _cnsp.getDirection();
		Div amt = new Div();
		amt.setSclass("mcb-amt");
		String sign = isIn(direction) ? "-" : "";
		amt.appendChild(label(sign + "$" + NumberFormatUtil.getIntegerString(_cnsp.getAmount()),
				isIn(direction) ? "mcb-amount mcb-in" : "mcb-amount"));
		if (DirectionEnum.OUT != direction)
			amt.appendChild(label(direction.getName(), "mcb-dir"));
		card.appendChild(amt);

		swipe.getDivContent().appendChild(card);

		// 右側按鈕 1：複製(帶到新增畫面)
		Button btnCopy = swipe.getBtnR1();
		btnCopy.setIconSclass("fa fa-copy fa-2x");
		btnCopy.addEventListener(Events.ON_CLICK, e -> {
			if (copyHandler != null)
				copyHandler.accept(_cnsp);
		});
		btnCopy.setVisible(true);

		// 右側按鈕 2：刪除
		swipe.setBtnR2Style(SwipeDivComposer.ActionStyle.DANGER);
		Button btnDel = swipe.getBtnR2();
		btnDel.setIconSclass("fa fa-trash fa-2x");
		btnDel.addEventListener(Events.ON_CLICK, e -> {
			String info = "[" + _cnsp.getDate() + "][" + _cnsp.getDescription() + "]["
					+ NumberFormatUtil.getIntegerString(_cnsp.getAmount()) + "]";
			HmsMessageBox.confirm("確認刪除消費" + info + "?", () -> {
				CnspBpuDel bpu = BpuFacade.getInstance().getBuilder(AcntBpuType.CNSP$DEL, _cnsp);
				if (bpu.build(new StringBuilder(), null)) {
					HmsNotification.info("刪除消費" + info + "成功。");
					search(searchedParam); // 依上次查詢的條件重新整理清單
				} else
					HmsNotification.error();
			});
		});
		btnDel.setVisible(true);

		return icd;
	}

	// -------------------------------------------------------------------------------
	private static boolean isIn(DirectionEnum _direction) {
		return DirectionEnum.IN == _direction || DirectionEnum.IN_ADV == _direction;
	}

	private static Label label(String _value, String _sclass) {
		Label lb = new Label(_value);
		lb.setSclass(_sclass);
		return lb;
	}

	private static String cateSclass(TypeCategoryEnum _cate) {
		return _cate == null || _cate == TypeCategoryEnum.UNDEFINED ? "" : "mcb-cat-" + _cate.name().toLowerCase();
	}

	private static String cateIcon(TypeCategoryEnum _cate) {
		if (_cate == null)
			return "fas fa-list-alt";
		switch (_cate) {
		case FOOD:
			return "fas fa-utensils";
		case TRAFFIC:
			return "fas fa-bus";
		case CLOTHES:
			return "fas fa-shopping-bag";
		case LIFE:
			return "fas fa-home";
		case ADDITIONAL:
			return "fas fa-gift";
		case DUTY:
			return "fas fa-heart";
		default:
			return "fas fa-list-alt";
		}
	}
}
