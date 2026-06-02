package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.BanjiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.BanjiView;


/**
 * 班级
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface BanjiService extends IService<BanjiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<BanjiView> selectListView(QueryWrapper<BanjiEntity> wrapper);
   	
   	BanjiView selectView(@Param("ew") QueryWrapper<BanjiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<BanjiEntity> wrapper);
   	

}

