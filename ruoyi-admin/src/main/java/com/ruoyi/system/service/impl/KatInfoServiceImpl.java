package com.ruoyi.system.service.impl;

import java.util.List;
import com.ruoyi.common.utils.DateUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.KatInfoMapper;
import com.ruoyi.system.domain.KatInfo;
import com.ruoyi.system.service.IKatInfoService;
import com.ruoyi.common.core.text.Convert;

/**
 * 个人信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-12-25
 */
@Service
public class KatInfoServiceImpl implements IKatInfoService 
{
    @Autowired
    private KatInfoMapper katInfoMapper;

    /**
     * 查询个人信息
     * 
     * @param personId 个人信息主键
     * @return 个人信息
     */
    @Override
    public KatInfo selectKatInfoByPersonId(Long personId)
    {
        return katInfoMapper.selectKatInfoByPersonId(personId);
    }

    /**
     * 查询个人信息列表
     * 
     * @param katInfo 个人信息
     * @return 个人信息
     */
    @Override
    public List<KatInfo> selectKatInfoList(KatInfo katInfo)
    {
        return katInfoMapper.selectKatInfoList(katInfo);
    }

    /**
     * 新增个人信息
     * 
     * @param katInfo 个人信息
     * @return 结果
     */
    @Override
    public int insertKatInfo(KatInfo katInfo)
    {
        katInfo.setCreateTime(DateUtils.getNowDate());
        return katInfoMapper.insertKatInfo(katInfo);
    }

    /**
     * 修改个人信息
     * 
     * @param katInfo 个人信息
     * @return 结果
     */
    @Override
    public int updateKatInfo(KatInfo katInfo)
    {
        katInfo.setUpdateTime(DateUtils.getNowDate());
        return katInfoMapper.updateKatInfo(katInfo);
    }

    /**
     * 批量删除个人信息
     * 
     * @param personIds 需要删除的个人信息主键
     * @return 结果
     */
    @Override
    public int deleteKatInfoByPersonIds(String personIds)
    {
        return katInfoMapper.deleteKatInfoByPersonIds(Convert.toStrArray(personIds));
    }

    /**
     * 删除个人信息信息
     * 
     * @param personId 个人信息主键
     * @return 结果
     */
    @Override
    public int deleteKatInfoByPersonId(Long personId)
    {
        return katInfoMapper.deleteKatInfoByPersonId(personId);
    }
}
