package Model

public Lecture extends Reader{
    public Lecture(String readerId, String fullName, String email)
    {
        super(readerId, fullName, email)
    }

    @Override
            public int getMaxBook(){
        return 5;
    }

    @Override
            public String toString(){
        return super.toString() + "Người đọc: Giảng viên - mượn tối đa " + getMaxBook + "cuốn";
    }
}