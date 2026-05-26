package hms_kernel.membership;

import java.time.LocalDate;

import org.apache.commons.beanutils.PropertyUtils;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import hms_kernel.AbstractHmsKernelInitTest;
import hms_kernel.TestUtil;
import hms_kernel.data.membership.MembershipDataService;
import hms_kernel.membership.type.EntityType;
import legion.DataServiceFactory;
import legion.util.DateUtil;

public class BizObjPointStmtTest extends AbstractHmsKernelInitTest {
	private static MembershipDataService dataService = DataServiceFactory.getInstance()
			.getService(MembershipDataService.class);

	private String targetUid;

	private Target target1, target2;

	@Before
	public void initMethod() {
		long l1 = DateUtil.toLong(LocalDate.now());
		long l2 = DateUtil.toLong(LocalDate.now().plusDays(1));
		target1 = new Target("pointSubjUid1", "entityUid1", 19999, 19999, l1, "remark1");
		target2 = new Target("pointSubjUid2", "entityUid2", 29999, 29999, l2, "remark2");
	}

	@Test
	public void testCRUD() throws Throwable {
		testCreatePointStmt();
		testUpdatePointStmt();
		testDeletePointStmt();
	}

	@Test
	@Ignore
	public void testCreatePointStmt() throws Throwable {
		/* create */
		PointStmt obj = PointStmt.newInstance(target1.pointSubjUid, target1.entityUid);
		PropertyUtils.copyProperties(obj, target1);
		assert obj.save();
		targetUid = obj.getUid();
		/* load */
		obj = dataService.loadPointStmt(targetUid);
		TestUtil.assertObjEqual(target1, obj);
	}

	@Test
	@Ignore
	public void testUpdatePointStmt() throws Throwable {
		PointStmt obj = dataService.loadPointStmt(targetUid);
		PropertyUtils.copyProperties(obj, target2);
		assert obj.save();
		/* load */
		obj = dataService.loadPointStmt(targetUid);
		TestUtil.assertObjEqual(target2, obj);
	}

	@Test
	@Ignore
	public void testDeletePointStmt() {
		assert dataService.loadPointStmt(targetUid).delete();
	}

	// -------------------------------------------------------------------------------
	public class Target {
		private String pointSubjUid;
		private String entityUid;
		private int qty; // 數量
		private int point; // 給點總額
		private long exeDate; // 執行日期
		private String remark; // 備註

		private Target(String pointSubjUid, String entityUid, int qty, int point, long exeDate, String remark) {
			this.pointSubjUid = pointSubjUid;
			this.entityUid = entityUid;
			this.qty = qty;
			this.point = point;
			this.exeDate = exeDate;
			this.remark = remark;
		}

		public String getPointSubjUid() {
			return pointSubjUid;
		}

		public String getEntityUid() {
			return entityUid;
		}

		public int getQty() {
			return qty;
		}

		public int getPoint() {
			return point;
		}

		public long getExeDate() {
			return exeDate;
		}

		public String getRemark() {
			return remark;
		}

	}
}
