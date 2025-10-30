package mk.ukim.finki.wp.lab.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.Data;
import mk.ukim.finki.wp.lab.model.BookReservation;
import mk.ukim.finki.wp.lab.service.BookReservationService;
import mk.ukim.finki.wp.lab.service.BookReservationServiceImpl;
import org.springframework.stereotype.Component;

import java.io.IOException;
@Data
@Component
@WebServlet(name = "BookReservationServlet", urlPatterns = "/bookReservation")
public class BookReservationServlet extends HttpServlet {

//    private final BookReservationServiceImpl bookReservationService;
//
//    public BookReservationServlet(BookReservationServiceImpl bookReservationService) {
//        this.bookReservationService = bookReservationService;
//    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String bookTitle = req.getParameter("bookTitle");
        String readerName = req.getParameter("readerName");
        String readerAddress = req.getParameter("readerAddress");
        int numCopies = Integer.parseInt(req.getParameter("numCopies"));

        String clientIp = req.getRemoteAddr();

//        BookReservation reservation = bookReservationService
//                .placeReservation(bookTitle, readerName, readerAddress, numCopies);

//        req.setAttribute("reservation", reservation);
        req.setAttribute("clientIp", clientIp);

        req.getRequestDispatcher("/reservationConfirmation.html").forward(req, resp);
    }
}
