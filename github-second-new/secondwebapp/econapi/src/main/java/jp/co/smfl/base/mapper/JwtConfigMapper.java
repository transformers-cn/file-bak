package jp.co.smfl.base.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import jp.co.smfl.base.dto.JwtConfigDto;

@Mapper
public interface JwtConfigMapper {
	public List<JwtConfigDto> findActiveJwtConfig();
	public String countActiveJwtConfig();
}
