package hms_kernel.membership;

import hms_kernel.HmsObjectModel;
import hms_kernel.data.membership.MembershipDataService;
import hms_kernel.membership.dto.PointStmtCreateObj;
import legion.DataServiceFactory;

public class PointStmt extends HmsObjectModel {

	// -------------------------------------------------------------------------------
	// ----------------------------------attributes-----------------------------------
	private String pointSubjUid;
	private String entityUid;
	private int qty; // 數量
	private int point; // 給點總額
	private long exeDate; // 執行日期
	private String remark; // 備註

	// -------------------------------------------------------------------------------
	// ----------------------------------constructor----------------------------------
	private PointStmt(String pointSubjUid, String entityUid) {
		this.pointSubjUid = pointSubjUid;
		this.entityUid = entityUid;
	}

	static PointStmt newInstance(String _pointSubjUid, String _entityUid) {
		PointStmt stmt = new PointStmt(_pointSubjUid, _entityUid);
		stmt.configNewInstance();
		return stmt;
	}

	public static PointStmt getInstance(String _uid, String _pointSubjUid, String _entityUid, long _objectCreateTime,
			long _objectUpdateTime) {
		PointStmt stmt = new PointStmt(_pointSubjUid, _entityUid);
		stmt.configGetInstance(_uid, _objectCreateTime, _objectUpdateTime);
		return stmt;
	}

	// -------------------------------------------------------------------------------
	// ---------------------------------getter&setter---------------------------------
	public String getPointSubjUid() {
		return pointSubjUid;
	}

	public void setPointSubjUid(String pointSubjUid) {
		this.pointSubjUid = pointSubjUid;
	}

	public String getEntityUid() {
		return entityUid;
	}

	public void setEntityUid(String entityUid) {
		this.entityUid = entityUid;
	}
	
	public int getQty() {
		return qty;
	}

	public void setQty(int qty) {
		this.qty = qty;
	}

	public int getPoint() {
		return point;
	}

	public void setPoint(int point) {
		this.point = point;
	}

	public long getExeDate() {
		return exeDate;
	}

	public void setExeDate(long exeDate) {
		this.exeDate = exeDate;
	}

	
	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	// -------------------------------------------------------------------------------
	// ----------------------------------ObjectModel----------------------------------
	@Override
	protected boolean save() {
		return DataServiceFactory.getInstance().getService(MembershipDataService.class).savePointStmt(this);
	}

	@Override
	public boolean delete() {
		return DataServiceFactory.getInstance().getService(MembershipDataService.class).deletePointStmt(this.getUid());
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointStmt-----------------------------------
	public static PointStmt create(PointStmtCreateObj _dto) {
		PointStmt stmt = newInstance(_dto.getPointSubjUid(), _dto.getEntityUid());
		stmt.setQty(_dto.getQty());
		stmt.setPoint(_dto.getPoint());
		stmt.setExeDate(_dto.getExeDate());
		stmt.setRemark(_dto.getRemark());
		return stmt.save() ?stmt : null;
	}
}
