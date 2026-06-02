package com.uie.service;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.IService;
import com.uie.utils.PageUtils;
import com.uie.entity.CuowufankuiEntity;
import java.util.List;
import java.util.Map;
import org.apache.ibatis.annotations.Param;
import com.uie.entity.view.CuowufankuiView;


/**
 * 错误反馈
 *
 * @author 
 * @email 
 * @date 2025-05-06 15:36:11
 */
public interface CuowufankuiService extends IService<CuowufankuiEntity> {

    PageUtils queryPage(Map<String, Object> params);
    
   	List<CuowufankuiView> selectListView(QueryWrapper<CuowufankuiEntity> wrapper);
   	
   	CuowufankuiView selectView(@Param("ew") QueryWrapper<CuowufankuiEntity> wrapper);
   	
   	PageUtils queryPage(Map<String, Object> params,QueryWrapper<CuowufankuiEntity> wrapper);
   	

}

