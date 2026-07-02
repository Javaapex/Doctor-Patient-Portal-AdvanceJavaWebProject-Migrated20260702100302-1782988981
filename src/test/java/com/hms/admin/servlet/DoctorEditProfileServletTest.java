package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class DoctorEditProfileServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private HttpSession session;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorEditProfileServlet servlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("doctorId")).thenReturn("1");
    }

    @Test
    public void testDoPost_SuccessfulUpdate() throws ServletException, IOException {
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(true);
        when(doctorDAO.getDoctorById(any(Integer.class))).thenReturn(new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", ""));

        servlet.doPost(request, response);

        assertEquals("doctor/edit_profile.jsp", response.sendRedirect());
        assertEquals("Doctor update Successfully", session.getAttribute("successMsgForD"));
        assertEquals(new Doctor(1, "John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", ""), session.getAttribute("doctorObj"));
    }

    @Test
    public void testDoPost_UnsuccessfulUpdate() throws ServletException, IOException {
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenReturn(false);

        servlet.doPost(request, response);

        assertEquals("doctor/edit_profile.jsp", response.sendRedirect());
        assertEquals("Something went wrong on server!", session.getAttribute("errorMsgForD"));
    }

    @Test
    public void testDoPost_NullInput() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn(null);

        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyInput() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn("");

        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_BoundaryValues() throws ServletException, IOException {
        when(request.getParameter("doctorId")).thenReturn("2147483647");

        assertThrows(NumberFormatException.class, () -> servlet.doPost(request, response));
    }

    @Test
    public void testDoPost_IOException() throws ServletException, IOException {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(doctorDAO.editDoctorProfile(any(Doctor.class))).thenThrow(new IOException());

        assertThrows(IOException.class, () -> servlet.doPost(request, response));
    }
}