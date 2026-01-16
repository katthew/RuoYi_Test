package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.KatInfo;

/**
 * 个人信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-12-25
 */
public interface KatInfoMapper 
{
    /**
     * 查询个人信息
     * 
     * @param personId 个人信息主键
     * @return 个人信息
     */
    public KatInfo selectKatInfoByPersonId(Long personId);

    /**
     * 查询个人信息列表
     * 
     * @param katInfo 个人信息
     * @return 个人信息集合
     */
    public List<KatInfo> selectKatInfoList(KatInfo katInfo);

    /**
     * 新增个人信息
     * 
     * @param katInfo 个人信息
     * @return 结果
     */
    public int insertKatInfo(KatInfo katInfo);

    /**
     * 修改个人信息
     * 
     * @param katInfo 个人信息
     * @return 结果
     */
    public int updateKatInfo(KatInfo katInfo);

    /**
     * 删除个人信息
     * 
     * @param personId 个人信息主键
     * @return 结果
     */
    public int deleteKatInfoByPersonId(Long personId);

    /**
     * 批量删除个人信息
     * 
     * @param personIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteKatInfoByPersonIds(String[] personIds);
}
