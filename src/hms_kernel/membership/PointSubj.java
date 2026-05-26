package hms_kernel.membership;

import hms_kernel.HmsObjectModel;
import hms_kernel.data.membership.MembershipDataService;
import legion.DataServiceFactory;

public class PointSubj extends HmsObjectModel {

	// -------------------------------------------------------------------------------
	// ----------------------------------attributes-----------------------------------
	private String desp; // 事由
	private int point; // 點數增減
	private String remark; // 備註
	private boolean active; // 啟用

	// -------------------------------------------------------------------------------
	// ----------------------------------constructor----------------------------------
	private PointSubj() {
	}

	static PointSubj newInstance() {
		PointSubj ps = new PointSubj();
		ps.configNewInstance();
		return ps;
	}

	public static PointSubj getInstance(String _uid, long _objectCreateTime, long _objectUpdateTime) {
		PointSubj ps = new PointSubj();
		ps.configGetInstance(_uid, _objectCreateTime, _objectUpdateTime);
		return ps;
	}

	// -------------------------------------------------------------------------------
	// ---------------------------------getter&setter---------------------------------
	public String getDesp() {
		return desp;
	}

	public void setDesp(String desp) {
		this.desp = desp;
	}

	public int getPoint() {
		return point;
	}

	public void setPoint(int point) {
		this.point = point;
	}

	public String getRemark() {
		return remark;
	}

	public void setRemark(String remark) {
		this.remark = remark;
	}
	
	public boolean isActive() {
		return active;
	}

	public void setActive(boolean active) {
		this.active = active;
	}
	
	// -------------------------------------------------------------------------------
	// ----------------------------------ObjectModel----------------------------------
	@Override
	protected boolean save() {
		return DataServiceFactory.getInstance().getService(MembershipDataService.class).savePointSubj(this);
	}

	@Override
	protected boolean delete() {
		return DataServiceFactory.getInstance().getService(MembershipDataService.class).deletePointSubj(this.getUid());
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointSubj-----------------------------------
	public static PointSubj create(String _desp, int _point, String _remark, boolean _active) {
		PointSubj ps = newInstance();
		ps.setDesp(_desp);
		ps.setPoint(_point);
		ps.setRemark(_remark);
		ps.setActive(_active);
		return ps.save() ? ps : null;
	}
}
