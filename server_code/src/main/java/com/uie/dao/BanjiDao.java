package com.uie.dao;

import com.uie.entity.BanjiEntity;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import java.util.List;
import java.util.Map;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.BanjiView;


/**
 * 班级
 * 
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface BanjiDao extends BaseMapper<BanjiEntity> {
	
	List<BanjiView> selectListView(@Param("ew") QueryWrapper<BanjiEntity> wrapper);

	List<BanjiView> selectListView(@Param("page")Page page,@Param("ew") QueryWrapper<BanjiEntity> wrapper);
	
	BanjiView selectView(@Param("ew") QueryWrapper<BanjiEntity> wrapper);


}
