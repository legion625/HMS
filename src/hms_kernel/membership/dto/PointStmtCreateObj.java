package hms_kernel.membership.dto;

public class PointStmtCreateObj {
	private String pointSubjUid;
	private String entityUid;
	private int qty; // 數量
	private int point; // 給點總額
	private long exeDate; // 執行日期
	private String remark; // 備註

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

}
