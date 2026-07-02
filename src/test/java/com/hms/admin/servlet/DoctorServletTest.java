package com.hms.admin.servlet;

.hms.admin.servlet;

import com.hms.dao.DoctorDAO;
import com.hms.db.DBConnection;
import com.hms.entity.Doctor;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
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
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class DoctorServletTest {

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private DoctorDAO doctorDAO;

    @Mock
    private DBConnection dbConnection;

    @InjectMocks
    private DoctorServlet doctorServlet;

    @BeforeEach
    public void setup() {
        when(request.getParameter("fullName")).thenReturn("John Doe");
        when(request.getParameter("dateOfBirth")).thenReturn("1990-01-01");
        when(request.getParameter("qualification")).thenReturn("MD");
        when(request.getParameter("specialist")).thenReturn("Cardiology");
        when(request.getParameter("email")).thenReturn("john.doe@example.com");
        when(request.getParameter("phone")).thenReturn("1234567890");
        when(request.getParameter("password")).thenReturn("password123");
    }

    @Test
    public void testDoPost_SuccesfulRegistration() throws ServletException, IOException {
        // Arrange
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "password123");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin/doctor.jsp");
        verify(request).getSession().setAttribute("successMsg", "Doctor added Successfully");
    }

    @Test
    public void testDoPost_UnsuccessfulRegistration() throws ServletException, IOException {
        // Arrange
        Doctor doctor = new Doctor("John Doe", "1990-01-01", "MD", "Cardiology", "john.doe@example.com", "1234567890", "password123");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(false);

        // Act
        doctorServlet.doPost(request, response);

        // Assert
        verify(response).sendRedirect("admin/doctor.jsp");
        verify(request).getSession().setAttribute("errorMsg", "Something went wrong on server!");
    }

    @Test
    public void testDoPost_NullRequestParameters() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("fullName")).thenReturn(null);
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(NullPointerException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_EmptyRequestParameters() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("fullName")).thenReturn("");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidDateOfBirth() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("dateOfBirth")).thenReturn("Invalid date");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidEmail() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("email")).thenReturn("invalid_email");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidPhone() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("phone")).thenReturn("invalid_phone");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }

    @Test
    public void testDoPost_InvalidPassword() throws ServletException, IOException {
        // Arrange
        when(request.getParameter("password")).thenReturn("invalid_password");
        when(doctorDAO.registerDoctor(any(Doctor.class))).thenReturn(true);

        // Act and Assert
        assertThrows(IllegalArgumentException.class, () -> doctorServlet.doPost(request, response));
    }
}