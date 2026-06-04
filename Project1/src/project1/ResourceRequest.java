/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package project1;

/**
 *
 * @author SAMSUNG
 */
class ResourceRequest {

    private String studentName;
    private String software;
    private int duration;

    private ResourceRequest(Builder builder) {
        this.studentName = builder.studentName;
        this.software= builder.software;
        this.duration = builder.duration;
    }

    public void show() {
        System.out.println(studentName + "  " + software + " " + duration + " ");
    }

    public static class Builder {

        private String studentName;
        private String software;
        private int duration;

        public Builder setStudentName(String name) {
            this.studentName = name;
            return this;
        }

        public Builder setSoftware(String software) {
            this.software = software;
            return this;
        }

        public Builder setDuration(int duration) {
            this.duration = duration;
            return this;
        }

        public ResourceRequest build() {
            return new ResourceRequest(this);
        }
    }
}
