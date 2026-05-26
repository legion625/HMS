package hms_kernel.data.membership;

import java.util.List;
import java.util.Map;

import hms_kernel.membership.Entity;
import hms_kernel.membership.GulooStamp;
import hms_kernel.membership.GulooStampCate;
import hms_kernel.membership.GulooStampCateConj;
import hms_kernel.membership.GulooStampEntityConj;
import hms_kernel.membership.PointStmt;
import hms_kernel.membership.PointSubj;

public class MembershipDataServiceImp implements MembershipDataService {

	private String source;

	// dao
	private MembershipDao mbrDao;
	private PointDao pointDao;

	@Override
	public void register(Map<String, String> _params) {
		if (_params == null || _params.isEmpty())
			return;

		source = _params.get("source");

		// dao
		mbrDao = new MembershipDao(source);
		pointDao = new PointDao(source);
	}

	@Override
	public void destroy() {
		// TODO Auto-generated method stub
	}

	// -------------------------------------------------------------------------------
	// ------------------------------------Entity-------------------------------------
	@Override
	public boolean saveEntity(Entity _ett) {
		return mbrDao.saveEntity(_ett);
	}

	@Override
	public boolean deleteEntity(String _uid) {
		return mbrDao.deleteEntity(_uid);
	}

	@Override
	public Entity loadEntity(String _uid) {
		return mbrDao.loadEntity(_uid);
	}

	@Override
	public List<Entity> loadEntityList() {
		return mbrDao.loadEntityList();
	}

	// -------------------------------------------------------------------------------
	// ----------------------------------GulooStamp-----------------------------------
	@Override
	public boolean saveGulooStamp(GulooStamp _gs) {
		return mbrDao.saveGulooStamp(_gs);
	}

	@Override
	public boolean deleteGulooStamp(String _uid) {
		return mbrDao.deleteGulooStamp(_uid);
	}

	@Override
	public GulooStamp loadGulooStamp(String _uid) {
		return mbrDao.loadGulooStamp(_uid);
	}

	@Override
	public List<GulooStamp> loadGulooStampList() {
		return mbrDao.loadGulooStampList();
	}

	// -------------------------------------------------------------------------------
	// -----------------------------GulooStampEntityConj------------------------------
	@Override
	public boolean saveGulooStampEntityConj(GulooStampEntityConj _gsEntityConj) {
		return mbrDao.saveGulooStampEntityConj(_gsEntityConj);
	}

	@Override
	public boolean deleteGulooStampEntityConj(String _uid) {
		return mbrDao.deleteGulooStampEntityConj(_uid);
	}

	@Override
	public GulooStampEntityConj loadGulooStampEntityConj(String _uid) {
		return mbrDao.loadGulooStampEntityConj(_uid);
	}

	@Override
	public List<GulooStampEntityConj> loadGulooStampEntityConjList(String _gsUid) {
		return mbrDao.loadGulooStampEntityConjList(_gsUid);
	}

	@Override
	public List<GulooStampEntityConj> loadGulooStampEntityConjListByEntity(String _entityUid) {
		return mbrDao.loadGulooStampEntityConjListByEntity(_entityUid);
	}

	// -------------------------------------------------------------------------------
	// --------------------------------GulooStampCate---------------------------------
	@Override
	public boolean saveGulooStampCate(GulooStampCate _gsc) {
		return mbrDao.saveGulooStampCate(_gsc);
	}

	@Override
	public boolean deleteGulooStampCate(String _uid) {
		return mbrDao.deleteGulooStampCate(_uid);
	}

	@Override
	public GulooStampCate loadGulooStampCate(String _uid) {
		return mbrDao.loadGulooStampCate(_uid);
	}

	@Override
	public List<GulooStampCate> loadGulooStampCateList() {
		return mbrDao.loadGulooStampCateList();
	}

	// -------------------------------------------------------------------------------
	// ------------------------------GulooStampCateConj-------------------------------
	@Override
	public boolean saveGulooStampCateConj(GulooStampCateConj _gscc) {
		return mbrDao.saveGulooStampCateConj(_gscc);
	}

	@Override
	public boolean deleteGulooStampCateConj(String _uid) {
		return mbrDao.deleteGulooStampCateConj(_uid);
	}

	@Override
	public GulooStampCateConj loadGulooStampCateConj(String _uid) {
		return mbrDao.loadGulooStampCateConj(_uid);
	}

	@Override
	public List<GulooStampCateConj> loadGulooStampCateConjList(String _gsUid) {
		return mbrDao.loadGulooStampCateConjList(_gsUid);
	}

	@Override
	public List<GulooStampCateConj> loadGulooStampCateConjListByCate(String _cateUid) {
		return mbrDao.loadGulooStampCateConjListByCate(_cateUid);
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointSubj-----------------------------------
	@Override
	public boolean savePointSubj(PointSubj _pointSubj) {
		return pointDao.savePointSubj(_pointSubj);
	}

	@Override
	public boolean deletePointSubj(String _uid) {
		return pointDao.deletePointSubj(_uid);
	}

	@Override
	public PointSubj loadPointSubj(String _uid) {
		return pointDao.loadPointSubj(_uid);
	}

	@Override
	public List<PointSubj> loadPointSubjList() {
		return pointDao.loadPointSubjList();
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointStmt-----------------------------------
	@Override
	public boolean savePointStmt(PointStmt _pointStmt) {
		return pointDao.savePointStmt(_pointStmt);
	}

	@Override
	public boolean deletePointStmt(String _uid) {
		return pointDao.deletePointStmt(_uid);
	}

	@Override
	public PointStmt loadPointStmt(String _uid) {
		return pointDao.loadPointStmt(_uid);
	}

	@Override
	public List<PointStmt> loadPointStmtList(String _pointSubjUid) {
		return pointDao.loadPointStmtList(_pointSubjUid);
	}

	@Override
	public List<PointStmt> loadPointStmtByEntity(String _entityUid) {
		return pointDao.loadPointStmtByEntity(_entityUid);
	}

}
