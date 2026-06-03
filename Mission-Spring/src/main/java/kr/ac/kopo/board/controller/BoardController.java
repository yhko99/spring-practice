package kr.ac.kopo.board.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import kr.ac.kopo.board.service.BoardService;
import kr.ac.kopo.board.vo.BoardVO;

@Controller
public class BoardController {

	@Autowired
	private BoardService boardService;
	
	@GetMapping("/board")
	public String listBoard(Model model) throws Exception {
		
		List<BoardVO> boardList = boardService.selectAllBoard();
		
		model.addAttribute("boardList", boardList);
		
		return "board/list";
	}
	
	// http://localhost:8080/Mission-Spring/board/3
	@GetMapping("/board/{no}")
	public void detailBoard(@PathVariable("no") int boardNo) {
		
		System.out.println("uri 게시물번호 : " + boardNo);
		
	}
	
	
	// http://localhost:8080/Mission-Spring/board/detail?no=3
	@GetMapping("/board/detail")
	public void detailBoard2(@RequestParam("no") int no) {
		
		System.out.println("상세게시물번호 : " + no);
	}
	
//	@GetMapping("/board/detail")
//	public void detailBoard(HttpServletRequest request) {
//		int no = Integer.parseInt(request.getParameter("no"));
//		System.out.println("상세게시물번호 : " + no);
//	}
	
	@GetMapping("/board/write")
	public String writeForm() {
		return "board/write";
	}
	
	@PostMapping("/board/write")
	public String write(BoardVO board) {
		
		System.out.println(board);
		
		return "redirect:/board";
	}

	/*
	@PostMapping("/board/write")
	public String write(@RequestParam("title") String title,
			@RequestParam("writer") String writer, 
			@RequestParam("content") String content) {
		
		BoardVO board = new BoardVO();
		board.setTitle(title);
		board.setWriter(writer);
		board.setContent(content);
		
		System.out.println(board);
		
		return "redirect:/board";
	}
	*/
}











