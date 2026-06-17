class Book {
    private int id;
    private String title;
    private String autherName;

    public int getId() {
        return id;
    }

    public Book(int id, String title, String autherName) {
        this.id = id;
        this.title = title;
        this.autherName = autherName;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getAutherName() {
        return autherName;
    }

    public void setAutherName(String autherName) {
        this.autherName = autherName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

}