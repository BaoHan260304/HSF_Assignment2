package com.quannm.hsf_assignment2.service.impl;

import com.quannm.hsf_assignment2.entity.Car;
import com.quannm.hsf_assignment2.entity.Customer;
import com.quannm.hsf_assignment2.entity.Review;
import com.quannm.hsf_assignment2.repository.CarDAO;
import com.quannm.hsf_assignment2.repository.CustomerDAO;
import com.quannm.hsf_assignment2.repository.ReviewDAO;
import com.quannm.hsf_assignment2.service.ReviewService;

import java.util.List;
import java.util.Optional;

public class ReviewServiceImpl implements ReviewService {

    private final ReviewDAO reviewDAO = new ReviewDAO();
    private final CustomerDAO customerDAO = new CustomerDAO();
    private final CarDAO carDAO = new CarDAO();

    @Override
    public Review createReview(Long customerId, Long carId, Integer reviewStar, String comment) {
        Customer customer = customerDAO.findById(customerId)
                .orElseThrow(() -> new RuntimeException("Customer not found with id: " + customerId));
        Car car = carDAO.findById(carId)
                .orElseThrow(() -> new RuntimeException("Car not found with id: " + carId));

        // Check if review already exists for this customer and car
        Review.ReviewId reviewId = new Review.ReviewId();
        reviewId.setCustomer(customerId);
        reviewId.setCar(carId);

        if (reviewDAO.findById(reviewId).isPresent()) {
            throw new IllegalStateException("Review already exists for this customer and car.");
        }

        Review review = new Review();
        review.setCustomer(customer);
        review.setCar(car);
        review.setReviewStar(reviewStar);
        review.setComment(comment);

        reviewDAO.save(review);
        return review;
    }

    @Override
    public List<Review> getReviewsByCar(Long carId) {
        return reviewDAO.findByCarId(carId);
    }

    @Override
    public List<Review> getReviewsByCustomer(Long customerId) {
        return reviewDAO.findByCustomerId(customerId);
    }

    @Override
    public Optional<Review> getReviewById(Long customerId, Long carId) {
        Review.ReviewId reviewId = new Review.ReviewId();
        reviewId.setCustomer(customerId);
        reviewId.setCar(carId);
        return reviewDAO.findById(reviewId);
    }

    @Override
    public Review updateReview(Long customerId, Long carId, Integer reviewStar, String comment) {
        Review.ReviewId reviewId = new Review.ReviewId();
        reviewId.setCustomer(customerId);
        reviewId.setCar(carId);

        Review existingReview = reviewDAO.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found for customer " + customerId + " and car " + carId));

        existingReview.setReviewStar(reviewStar);
        existingReview.setComment(comment);

        reviewDAO.save(existingReview);
        return existingReview;
    }

    @Override
    public void deleteReview(Long customerId, Long carId) {
        Review.ReviewId reviewId = new Review.ReviewId();
        reviewId.setCustomer(customerId);
        reviewId.setCar(carId);
        reviewDAO.deleteById(reviewId);
    }
}