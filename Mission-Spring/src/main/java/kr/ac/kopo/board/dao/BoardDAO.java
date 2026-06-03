package kr.ac.kopo.board.dao;

import java.util.List;

import kr.ac.kopo.board.vo.BoardVO;

public interface BoardDAO {

	/**
	 * 전체게시글조회
	 * @return List<BoardVO> 전체게시글
	 */
	List<BoardVO> selectList();
}
