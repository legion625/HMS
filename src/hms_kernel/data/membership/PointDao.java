package hms_kernel.data.membership;

import java.sql.ResultSet;
import java.util.List;

import hms_kernel.membership.PointStmt;
import hms_kernel.membership.PointSubj;
import legion.data.service.PgDao;
import legion.data.service.PgDao.ColType;
import legion.util.LogUtil;

class PointDao extends PgDao {

	protected PointDao(String source) {
		super(source);
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointSubj-----------------------------------
	private final static String TB_POINT_SUBJ = "mbr_point_subj";
	private final static String COL_POINT_SUBJ$_desp = "desp";
	private final static String COL_POINT_SUBJ$_point = "point";
	private final static String COL_POINT_SUBJ$_remark = "remark";
	private final static String COL_POINT_SUBJ$_active = "active";

	boolean savePointSubj(PointSubj _pointSubj) {
		DbColumn<PointSubj>[] cols = new DbColumn[] {
				DbColumn.of(COL_POINT_SUBJ$_desp, ColType.STRING, PointSubj::getDesp), //
				DbColumn.of(COL_POINT_SUBJ$_point, ColType.INT, PointSubj::getPoint), //
				DbColumn.of(COL_POINT_SUBJ$_remark, ColType.STRING, PointSubj::getRemark), //
				DbColumn.of(COL_POINT_SUBJ$_active, ColType.BOOLEAN, PointSubj::isActive), //
		};
		return saveObject(TB_POINT_SUBJ, cols, _pointSubj);
	}

	boolean deletePointSubj(String _uid) {
		return deleteObject(TB_POINT_SUBJ, _uid);
	}

	private PointSubj parsePointSubj(ResultSet _rs) {
		try {
			PointSubj subj = PointSubj.getInstance(parseUid(_rs), parseObjectCreateTime(_rs),
					parseObjectUpdateTime(_rs));
			/* pack attributes */
			subj.setDesp(_rs.getString(COL_POINT_SUBJ$_desp));
			subj.setPoint(_rs.getInt(COL_POINT_SUBJ$_point));
			subj.setRemark(_rs.getString(COL_POINT_SUBJ$_remark));
			subj.setActive(_rs.getBoolean(COL_POINT_SUBJ$_active));
			return subj;
		} catch (Throwable e) {
			LogUtil.log(e);
			return null;
		}
	}

	PointSubj loadPointSubj(String _uid) {
		return loadObject(TB_POINT_SUBJ, _uid, this::parsePointSubj);
	}

	List<PointSubj> loadPointSubjList(){
		return loadObjectList(TB_POINT_SUBJ,  this::parsePointSubj);
	}

	// -------------------------------------------------------------------------------
	// -----------------------------------PointStmt-----------------------------------
	private final static String TB_POINT_STMT = "mbr_point_stmt";
	private final static String COL_POINT_STMT$_point_subj_uid = "point_subj_uid";
	private final static String COL_POINT_STMT$_entity_uid = "entity_uid";
	private final static String COL_POINT_STMT$_qty = "qty";
	private final static String COL_POINT_STMT$_point = "point";
	private final static String COL_POINT_STMT$_exe_date = "exe_date";
	private final static String COL_POINT_STMT$_remark = "remark";
	
	boolean savePointStmt(PointStmt _pointStmt) {
		DbColumn<PointStmt>[] cols = new DbColumn[] {
				DbColumn.of(COL_POINT_STMT$_point_subj_uid, ColType.STRING, PointStmt::getPointSubjUid), //
				DbColumn.of(COL_POINT_STMT$_entity_uid, ColType.STRING, PointStmt::getEntityUid), //
				DbColumn.of(COL_POINT_STMT$_qty, ColType.INT, PointStmt::getQty), //
				DbColumn.of(COL_POINT_STMT$_point, ColType.INT, PointStmt::getPoint), //
				DbColumn.of(COL_POINT_STMT$_exe_date, ColType.LONG, PointStmt::getExeDate), //
				DbColumn.of(COL_POINT_STMT$_remark, ColType.STRING, PointStmt::getRemark), //
		};
		return saveObject(TB_POINT_STMT, cols, _pointStmt);
	}

	boolean deletePointStmt(String _uid) {
		return deletePointStmt(_uid);
	}

	private PointStmt parsePointStmt(ResultSet _rs) {
		try {
			String pointSubjUid = _rs.getString(COL_POINT_STMT$_point_subj_uid);
			String entityUid =  _rs.getString(COL_POINT_STMT$_entity_uid);
			PointStmt stmt = PointStmt.getInstance(parseUid(_rs),
					pointSubjUid, entityUid,
					parseObjectCreateTime(_rs),
					parseObjectUpdateTime(_rs));
			/* pack attributes */
			stmt.setQty(_rs.getInt(COL_POINT_STMT$_qty));
			stmt.setPoint(_rs.getInt(COL_POINT_STMT$_point));
			stmt.setExeDate(_rs.getLong(COL_POINT_STMT$_exe_date));
			stmt.setRemark(_rs.getString(COL_POINT_STMT$_remark));
			return stmt;
		} catch (Throwable e) {
			LogUtil.log(e);
			return null;
		}
	}
	
	PointStmt loadPointStmt(String _uid) {
		return loadObject(TB_POINT_STMT, _uid, this::parsePointStmt);
	}

	List<PointStmt> loadPointStmtList(String _pointSubjUid){
		return loadObjectList(TB_POINT_STMT, COL_POINT_STMT$_point_subj_uid, _pointSubjUid, this::parsePointStmt);
	}

	List<PointStmt> loadPointStmtByEntity(String _entityUid){
		return loadObjectList(TB_POINT_STMT, COL_POINT_STMT$_entity_uid, _entityUid, this::parsePointStmt);
	}
	

}
