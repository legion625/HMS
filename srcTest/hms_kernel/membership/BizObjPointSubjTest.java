package hms_kernel.membership;

import java.time.LocalDate;

import org.apache.commons.beanutils.PropertyUtils;
import org.junit.Before;
import org.junit.Ignore;
import org.junit.Test;

import hms_kernel.AbstractHmsKernelInitTest;
import hms_kernel.TestUtil;
import hms_kernel.data.membership.MembershipDataService;
import hms_kernel.membership.BizObjEntityTest.Target;
import hms_kernel.membership.type.EntityType;
import legion.DataServiceFactory;
import legion.util.DateUtil;

public class BizObjPointSubjTest extends AbstractHmsKernelInitTest {

	private static MembershipDataService dataService = DataServiceFactory.getInstance()
			.getService(MembershipDataService.class);

	private String targetUid;

	private Target target1, target2;

	@Before
	public void initMethod() {
		long l1 = DateUtil.toLong(LocalDate.now());
		long l2 = DateUtil.toLong(LocalDate.now().plusDays(1));
		target1 = new Target("desp1", 19999, "remark1", false);
		target2 = new Target("desp2", 29999, "remark2", true);
	}

	@Test
	public void testCRUD() throws Throwable {
		testCreatePointSubj();
		testUpdatePointSubj();
		testDeletePointSubj();
	}

	@Test
	@Ignore
	public void testCreatePointSubj() throws Throwable {
		/* create */
		PointSubj obj = PointSubj.newInstance();
		PropertyUtils.copyProperties(obj, target1);
		assert obj.save();
		targetUid = obj.getUid();
		/* load */
		obj = dataService.loadPointSubj(targetUid);
		TestUtil.assertObjEqual(target1, obj);
	}

	@Test
	@Ignore
	public void testUpdatePointSubj() throws Throwable {
		PointSubj obj = dataService.loadPointSubj(targetUid);
		PropertyUtils.copyProperties(obj, target2);
		assert obj.save();
		/* load */
		obj = dataService.loadPointSubj(targetUid);
		TestUtil.assertObjEqual(target2, obj);
	}

	@Test
	@Ignore
	public void testDeletePointSubj() {
		assert dataService.loadPointSubj(targetUid).delete();
	}

	// -------------------------------------------------------------------------------
	public class Target {
		private String desp; // 事由
		private int point; // 點數增減
		private String remark; // 備註
		private boolean active; // 啟用

		private Target(String desp, int point, String remark, boolean active) {
			this.desp = desp;
			this.point = point;
			this.remark = remark;
			this.active = active;
		}

		public String getDesp() {
			return desp;
		}

		public int getPoint() {
			return point;
		}

		public String getRemark() {
			return remark;
		}

		public boolean isActive() {
			return active;
		}

	}
}
