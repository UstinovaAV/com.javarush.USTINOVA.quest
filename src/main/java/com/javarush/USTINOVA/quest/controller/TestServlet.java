package com.javarush.USTINOVA.quest.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import com.javarush.USTINOVA.quest.service.TestService;
import com.javarush.USTINOVA.quest.model.Question;
import com.javarush.USTINOVA.quest.model.Answer;
import java.io.IOException;
import java.util.List;

@WebServlet("/test")
public class TestServlet extends HttpServlet {

    private TestService testService;

    @Override
    public void init() throws ServletException {
        testService = new TestService();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        String playerName = (String) session.getAttribute("playerName");
        if (playerName == null) {
            playerName = request.getParameter("name");
            if (playerName != null && !playerName.isEmpty()) {
                session.setAttribute("playerName", playerName);
                session.setAttribute("gamesPlayed", 0);
            }
        }

        Integer step = (Integer) session.getAttribute("step");
        if (step == null) {
            step = 1;
            session.setAttribute("step", step);
        }

        String path = (String) session.getAttribute("path");

        Question question = testService.getQuestion(step);
        List<Answer> answers;

        if (step == 1) {
            answers = testService.getAnswers(1);
        } else {
            answers = testService.getAnswersForPath(path);
        }

        request.setAttribute("playerName", playerName);
        request.setAttribute("question", question);
        request.setAttribute("answers", answers);
        request.setAttribute("step", step);

        request.getRequestDispatcher("index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        Integer step = (Integer) session.getAttribute("step");
        if (step == null) {
            step = 1;
        }

        String path = (String) session.getAttribute("path");

        String restart = request.getParameter("restart");
        if ("true".equals(restart)) {
            session.removeAttribute("step");
            session.removeAttribute("path");
            session.removeAttribute("result");
            session.setAttribute("step", 1);
            response.sendRedirect("/quest/test");
            return;
        }

        String answerIdStr = request.getParameter("answerId");

        if (answerIdStr != null) {
            int answerId = Integer.parseInt(answerIdStr);

            if (step == 1) {

                if (answerId == 11) {
                    path = "frontend";
                } else if (answerId == 12) {
                    path = "backend";
                }
                session.setAttribute("path", path);
                session.setAttribute("step", 2);
            } else {
                String result = testService.getResult(answerId, path);
                session.setAttribute("result", result);

                Integer gamesPlayed = (Integer) session.getAttribute("gamesPlayed");
                if (gamesPlayed == null) {
                    gamesPlayed = 0;
                }
                session.setAttribute("gamesPlayed", gamesPlayed + 1);
            }
        }

        response.sendRedirect("/quest/test");
    }
}