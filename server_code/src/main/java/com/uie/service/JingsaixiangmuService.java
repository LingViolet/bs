package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.JingsaixiangmuEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.JingsaixiangmuView;


/**
 * 竞赛项目
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface JingsaixiangmuService extends IService<JingsaixiangmuEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<JingsaixiangmuView> selectListView(QueryWrapper<JingsaixiangmuEntity> wrapper);
   	
   	JingsaixiangmuView selectView(@Param("ew") QueryWrapper<JingsaixiangmuEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<JingsaixiangmuEntity> wrapper);
   	

}

