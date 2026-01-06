package com.codegnan.web;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import com.codegnan.dto.Player;
import com.codegnan.service.PlayerService;
import com.codegnan.service.PlayerServiceImpl;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("*.do")
public class ControllerServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    PlayerService service = new PlayerServiceImpl();

    // -------------------- GET --------------------
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String uri = request.getRequestURI();
        response.setContentType("text/html");

        // Handle list.do
        if (uri.endsWith("list.do")) {
            try (PrintWriter out = response.getWriter()) {

                List<Player> players = service.getAllPlayers();

                if (players == null || players.isEmpty()) {
                    out.println("<h3 style='color:red' align='center'>No Players Found</h3>");
                } else {
                    out.println("<html><body bgcolor='DDF7F3'><center><br><br>");
                    out.println("<h2 style='color:green'>Player List</h2>");
                    out.println("<table border='1' cellpadding='10'>");
                    out.println("<tr style='background-color:lightgray'>"
                            + "<th>Player ID</th><th>Name</th><th>Sport</th><th>Team</th><th>Action</th></tr>");

                    for (Player p : players) {
                        out.println("<tr>");
                        out.println("<td>" + p.getPid() + "</td>");
                        out.println("<td>" + p.getPname() + "</td>");
                        out.println("<td>" + p.getSport() + "</td>");
                        out.println("<td>" + p.getTeam() + "</td>");
                        out.println("<td>"
                                + "<a href='edit.do?pid=" + p.getPid() + "'>Edit</a> | "
                                + "<form action='delete.do' method='post' style='display:inline;'>"
                                + "<input type='hidden' name='pid' value='" + p.getPid() + "'>"
                                + "<input type='submit' value='Delete' "
                                + "onclick=\"return confirm('Are you sure?')\">"
                                + "</form></td>");
                        out.println("</tr>");
                    }
                    out.println("</table></center></body></html>");
                }
            }
        }
        // Handle edit.do
        else if (uri.endsWith("edit.do")) {
            int pid = Integer.parseInt(request.getParameter("pid"));
            Player player = service.getPlayerById(pid);

            try (PrintWriter out = response.getWriter()) {
                if (player == null) {
                    forward("/notexisted.html", request, response);
                } else {
                    printEditForm(out, player);
                }
            }
        }
    }

    // -------------------- POST --------------------
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        String uri = request.getRequestURI();

        try (PrintWriter out = response.getWriter()) {

            // ADD PLAYER
            if (uri.endsWith("addPlayer.do")) {

                int pid = Integer.parseInt(request.getParameter("pid"));
                String pname = request.getParameter("pname");
                String sport = request.getParameter("sport");
                String team = request.getParameter("team");

                Player player = new Player(pid, pname, sport, team);
                String status = service.addPlayer(player);
                redirectToPage(status, request, response);
            }

            // SEARCH PLAYER
            else if (uri.endsWith("searchPlayer.do")) {

                int pid = Integer.parseInt(request.getParameter("pid"));
                Player player = service.getPlayerById(pid);

                if (player == null) {
                    forward("/notexisted.html", request, response);
                } else {
                    out.println("<html><body bgcolor='DDF7E3'><center><br><br><table border='1'>");
                    out.println("<tr><td>Player ID</td><td>" + player.getPid() + "</td></tr>");
                    out.println("<tr><td>Name</td><td>" + player.getPname() + "</td></tr>");
                    out.println("<tr><td>Sport</td><td>" + player.getSport() + "</td></tr>");
                    out.println("<tr><td>Team</td><td>" + player.getTeam() + "</td></tr>");
                    out.println("</table></center></body></html>");
                }
            }

            // DELETE PLAYER
            else if (uri.endsWith("delete.do")) {

                int pid = Integer.parseInt(request.getParameter("pid"));
                String status = service.deletePlayer(pid);
                redirectToPage(status, request, response);
            }

            // UPDATE PLAYER
            else if (uri.endsWith("update.do")) {

                int pid = Integer.parseInt(request.getParameter("pid"));
                String pname = request.getParameter("pname");
                String sport = request.getParameter("sport");
                String team = request.getParameter("team");

                Player player = new Player(pid, pname, sport, team);
                String status = service.updatePlayer(player);
                redirectToPage(status, request, response);
            }

            // GET EDIT FORM
            else if (uri.endsWith("editPlayerForm.do")) {

                int pid = Integer.parseInt(request.getParameter("pid"));
                Player player = service.getPlayerById(pid);

                if (player == null) {
                    forward("/notexisted.html", request, response);
                } else {
                    printEditForm(out, player);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            try (PrintWriter out = response.getWriter()) {
                out.println("<h3 style='color:red'>Error Occurred : " + e.getMessage() + "</h3>");
            }
        }
    }

    // -------------------- EDIT FORM --------------------
    private void printEditForm(PrintWriter out, Player player) {

        out.println("<html><body bgcolor='FAF1E4'><center>");
        out.println("<h2 style='color:blue'>Edit Player</h2>");
        out.println("<form action='update.do' method='post'>");
        out.println("<table>");

        out.println("<tr><td>Player ID:</td><td>"
                + "<input type='text' name='pid' value='" + player.getPid() + "' readonly></td></tr>");

        out.println("<tr><td>Name:</td><td>"
                + "<input type='text' name='pname' value='" + player.getPname() + "'></td></tr>");

        out.println("<tr><td>Sport:</td><td>"
                + "<input type='text' name='sport' value='" + player.getSport() + "'></td></tr>");

        out.println("<tr><td>Team:</td><td>"
                + "<input type='text' name='team' value='" + player.getTeam() + "'></td></tr>");

        out.println("<tr><td colspan='2' align='center'>"
                + "<input type='submit' value='Update'></td></tr>");

        out.println("</table></form></center></body></html>");
    }

    // -------------------- REDIRECT --------------------
    private void redirectToPage(String status,
            HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        switch (status.toLowerCase()) {
            case "success" -> forward("/success.html", request, response);
            case "failure" -> forward("/failure.html", request, response);
            case "existed" -> forward("/existed.html", request, response);
            default -> forward("/error.html", request, response);
        }
    }

    private void forward(String page,
            HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        RequestDispatcher rd = request.getRequestDispatcher(page);
        rd.forward(request, response);
    }
}
