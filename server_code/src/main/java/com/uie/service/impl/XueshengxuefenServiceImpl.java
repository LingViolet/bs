package com.uie.service.impl;

import org.springframework.stereotype.Service;
import java.util.Map;
import java.util.List;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.uie.utils.PageUtils;
import com.uie.utils.Query;


import com.uie.dao.XueshengxuefenDao;
import com.uie.entity.XueshengxuefenEntity;
import com.uie.service.XueshengxuefenService;
import com.uie.entity.view.XueshengxuefenView;

@Service("xueshengxuefenService")
public class XueshengxuefenServiceImpl extends ServiceImpl<XueshengxuefenDao, XueshengxuefenEntity> implements XueshengxuefenService {



    @Override
    public PageUtils queryPage(Map<String, Object> params) {
        Page<XueshengxuefenEntity> page = baseMapper.selectPage(new Query<XueshengxuefenEntity>(params).getPage(),new QueryWrapper<XueshengxuefenEntity>());
        return new PageUtils(page);
    }
    
    @Override
	public PageUtils queryPage(Map<String, Object> params, QueryWrapper<XueshengxuefenEntity> wrapper) {
        Page<XueshengxuefenEntity> page = baseMapper.selectPage(new Query<XueshengxuefenEntity>(params).getPage(),wrapper);
        Page<XueshengxuefenView> pageVo = (Page<XueshengxuefenView>)page.convert(XueshengxuefenView::new);
	    return new PageUtils(pageVo);
 	}
    
	@Override
	public List<XueshengxuefenView> selectListView(QueryWrapper<XueshengxuefenEntity> wrapper) {
		return baseMapper.selectListView(wrapper);
	}

	@Override
	public XueshengxuefenView selectView(QueryWrapper<XueshengxuefenEntity> wrapper) {
		return baseMapper.selectView(wrapper);
	}


}
