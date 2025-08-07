package com.mohan.quiz;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class QuizServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Simple test: if ?test=true is passed, return the test message
        String testParam = request.getParameter("test");
        if ("true".equalsIgnoreCase(testParam)) {
            response.setContentType("text/plain");
            response.getWriter().write("QuizServlet is working!");
            return;
        }

        // Full quiz page logic starts here
        HttpSession session = request.getSession();
        if (session.getAttribute("startTime") == null) {
            session.setAttribute("startTime", System.currentTimeMillis());
        }

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>General Knowledge Quiz</title>");
        out.println("<script>");
        out.println("let duration = 30 * 60;");
        out.println("function startTimer() {");
        out.println("  let display = document.getElementById('timer');");
        out.println("  let countdown = setInterval(function () {");
        out.println("    let minutes = Math.floor(duration / 60);");
        out.println("    let seconds = duration % 60;");
        out.println("    display.textContent = minutes + ':' + (seconds < 10 ? '0' : '') + seconds;");
        out.println("    duration--;");
        out.println("    if (duration < 0) { clearInterval(countdown); alert('Time\\'s up! Submitting quiz.'); document.forms[0].submit(); }");
        out.println("  }, 1000);");
        out.println("}");
        out.println("window.onload = startTimer;");
        out.println("</script></head><body>");

        out.println("<h2>General Knowledge Quiz</h2>");
        out.println("<div>Time Remaining: <span id='timer'>30:00</span></div><br>");
        out.println("<form method='post' action='quiz'>");

        // Your quiz questions here (same as your current code)
        out.println("<p>Q1: Who is the Prime Minister of India in 2025?</p>");
        out.println("<input type='radio' name='q1' value='Narendra Modi'/> Narendra Modi<br>");
        out.println("<input type='radio' name='q1' value='Rahul Gandhi'/> Rahul Gandhi<br>");
        out.println("<input type='radio' name='q1' value='Amit Shah'/> Amit Shah<br><br>");

        out.println("<p>Q2: What is the capital of Australia?</p>");
        out.println("<input type='radio' name='q2' value='Sydney'/> Sydney<br>");
        out.println("<input type='radio' name='q2' value='Canberra'/> Canberra<br>");
        out.println("<input type='radio' name='q2' value='Melbourne'/> Melbourne<br><br>");

        out.println("<p>Q3: Which planet is known as the Red Planet?</p>");
        out.println("<input type='radio' name='q3' value='Mars'/> Mars<br>");
        out.println("<input type='radio' name='q3' value='Jupiter'/> Jupiter<br>");
        out.println("<input type='radio' name='q3' value='Venus'/> Venus<br><br>");

        out.println("<p>Q4: Who wrote 'Romeo and Juliet'?</p>");
        out.println("<input type='radio' name='q4' value='Shakespeare'/> William Shakespeare<br>");
        out.println("<input type='radio' name='q4' value='Charles Dickens'/> Charles Dickens<br>");
        out.println("<input type='radio' name='q4' value='Jane Austen'/> Jane Austen<br><br>");

        out.println("<p>Q5: What is the largest ocean on Earth?</p>");
        out.println("<input type='radio' name='q5' value='Pacific'/> Pacific Ocean<br>");
        out.println("<input type='radio' name='q5' value='Atlantic'/> Atlantic Ocean<br>");
        out.println("<input type='radio' name='q5' value='Indian'/> Indian Ocean<br><br>");

        out.println("<p>Q6: What is the national animal of India?</p>");
        out.println("<input type='radio' name='q6' value='Tiger'/> Tiger<br>");
        out.println("<input type='radio' name='q6' value='Lion'/> Lion<br>");
        out.println("<input type='radio' name='q6' value='Elephant'/> Elephant<br><br>");

        out.println("<p>Q7: Which is the smallest continent?</p>");
        out.println("<input type='radio' name='q7' value='Australia'/> Australia<br>");
        out.println("<input type='radio' name='q7' value='Europe'/> Europe<br>");
        out.println("<input type='radio' name='q7' value='Antarctica'/> Antarctica<br><br>");

        out.println("<p>Q8: Who invented the light bulb?</p>");
        out.println("<input type='radio' name='q8' value='Thomas Edison'/> Thomas Edison<br>");
        out.println("<input type='radio' name='q8' value='Nikola Tesla'/> Nikola Tesla<br>");
        out.println("<input type='radio' name='q8' value='Albert Einstein'/> Albert Einstein<br><br>");

        out.println("<p>Q9: How many continents are there in the world?</p>");
        out.println("<input type='radio' name='q9' value='7'/> 7<br>");
        out.println("<input type='radio' name='q9' value='6'/> 6<br>");
        out.println("<input type='radio' name='q9' value='8'/> 8<br><br>");

        out.println("<p>Q10: What is the currency of Japan?</p>");
        out.println("<input type='radio' name='q10' value='Yen'/> Yen<br>");
        out.println("<input type='radio' name='q10' value='Won'/> Won<br>");
        out.println("<input type='radio' name='q10' value='Dollar'/> Dollar<br><br>");

        out.println("<input type='submit' value='Submit Quiz'/>");
        out.println("</form>");
        out.println("</body></html>");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        long startTime = (long) session.getAttribute("startTime");
        long elapsed = (System.currentTimeMillis() - startTime) / 1000;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head><title>Quiz Result</title></head><body>");

        if (elapsed > 1800) {
            out.println("<h2>Time's up! You cannot submit the quiz.</h2>");
        } else {
            int score = 0;

            if ("Narendra Modi".equalsIgnoreCase(request.getParameter("q1"))) score++;
            if ("Canberra".equalsIgnoreCase(request.getParameter("q2"))) score++;
            if ("Mars".equalsIgnoreCase(request.getParameter("q3"))) score++;
            if ("Shakespeare".equalsIgnoreCase(request.getParameter("q4"))) score++;
            if ("Pacific".equalsIgnoreCase(request.getParameter("q5"))) score++;
            if ("Tiger".equalsIgnoreCase(request.getParameter("q6"))) score++;
            if ("Australia".equalsIgnoreCase(request.getParameter("q7"))) score++;
            if ("Thomas Edison".equalsIgnoreCase(request.getParameter("q8"))) score++;
            if ("7".equals(request.getParameter("q9"))) score++;
            if ("Yen".equalsIgnoreCase(request.getParameter("q10"))) score++;

            out.println("<h2>Your Score: " + score + "/10</h2>");
        }

        out.println("<a href='quiz'>Try Again</a>");
        out.println("</body></html>");
    }
}
