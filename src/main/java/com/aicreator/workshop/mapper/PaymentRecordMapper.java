package com.aicreator.workshop.mapper;

import com.mybatisflex.core.BaseMapper;
import com.aicreator.workshop.model.entity.PaymentRecord;
import org.apache.ibatis.annotations.Mapper;

/**
 * 支付记录 Mapper
 *
 * @author AI创写工坊
 */
@Mapper
public interface PaymentRecordMapper extends BaseMapper<PaymentRecord> {
}
