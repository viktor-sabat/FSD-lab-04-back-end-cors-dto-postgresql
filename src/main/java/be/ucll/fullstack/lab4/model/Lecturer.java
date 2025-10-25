package be.ucll.fullstack.lab4.model;

import jakarta.validation.constraints.NotNull;


    public class Lecturer {

        private Long id;

        @NotNull
        private String expertise;

        @NotNull
        private String name;

        protected Lecturer() {}

        public Lecturer(String name, String expertise) {
            this.name = name;
            this.expertise = expertise;
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public void setName( String name) {
            this.name = name;
        }

        public String getExpertise() {
            return expertise;
        }

        public void setExpertise(String expertise) {
            this.expertise = expertise;
        }

    }