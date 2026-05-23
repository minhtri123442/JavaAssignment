package Model;

public Student extends Reader {
    public Student(String readerId, String fullName, String email)
    {
        super(readderId,fullName, email)
    }

    @Override
            public int getMaxBook() {
        return 3;
    }


    @Override
            public String toString() {
        return super.toString() + "Người đọc: Sinh viên - mượn tối đa " + getMaxBook + "cuốn";
    }

}