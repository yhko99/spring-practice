package kr.ac.kopo;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import kr.ac.kopo.board.dao.BoardDAO;

@ExtendWith(SpringExtension.class)
@ContextConfiguration(locations = {"classpath:config/spring/spring-mvc.xml"})
public class BoardDAOTest {
	
	@Autowired
	private BoardDAO boardDAO;
	
	@Test
	public void 전체게시글조회Test() throws Exception {
		assertNotNull(boardDAO.selectList());
	}
}
