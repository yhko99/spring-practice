package kr.ac.kopo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.List;

import javax.sql.DataSource;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mybatis.spring.SqlSessionTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import kr.ac.kopo.board.vo.BoardVO;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:config/spring/spring-mvc.xml"})
public class MyBatisTest {

	@Autowired
	private DataSource ds;
	
	@Autowired
	private SqlSessionTemplate sqlSession;

	@Disabled
	@Test
	public void ds테스트() throws Exception {
		assertNotNull(ds);
	}
	
	@Disabled
	@Test
	public void sqlSessionTemplate테스트() throws Exception {
		assertNotNull(sqlSession);
	}
	
	@Disabled
	@Test
	public void 전체게시글테스트() throws Exception {
		List<BoardVO> boardList = sqlSession.selectList("board.dao.BoardDAO.selectList");
		//assertNotNull(boardList);
		assertEquals(boardList.size(), 1);
		for(BoardVO board : boardList) {
			System.out.println(board);
		}
	}
	
	@Test
	public void 상세게시글테스트() throws Exception {
		BoardVO board = sqlSession.selectOne("board.dao.BoardDAO.selectOne", 1);
		assertNotNull(board);
		System.out.println(board);
		
	}
}










