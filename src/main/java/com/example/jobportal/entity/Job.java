
package com.example.jobportal.entity;

// JPA関連のアノテーション
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.OneToMany;

// JavaのList型（複数のオブジェクトをまとめて管理する）
import java.util.List;

// このクラスをデータベースのテーブルと対応させる
@Entity

// データベース上のテーブル名を「jobs」にする
@Table(name = "jobs")
public class Job {

    // 主キー（レコードを識別するためのID）
    @Id

    // IDをデータベース側で自動採番する
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 求人タイトル
    private String title;

    // 会社名
    private String company;

    // 求人カテゴリー
    private String category;

    // 雇用形態
    private String type;

    // 最低給与
    // データベースのカラム名を salary_min にする
    @Column(name = "salary_min")
    private Integer salaryMin;

    // 最高給与
    // データベースのカラム名を salary_max にする
    @Column(name = "salary_max")
    private Integer salaryMax;

    // 勤務地
    private String location;

    // 必要な経験
    private String experience;

    // 必要な学歴
    private String degree;

    // 求人の詳細説明
    // データベース上ではTEXT型として保存する
    @Column(columnDefinition = "TEXT")
    private String description;


    // --------------------------------
    // 他のエンティティとのリレーション
    // --------------------------------

    // 1つの求人に複数の仕事内容を紐づける
    @OneToMany(mappedBy = "job")
    private List<JobResponsibility> responsibilities;

    // 1つの求人に複数のスキルを紐づける
    @OneToMany(mappedBy = "job")
    private List<JobSkill> skills;

    // 1つの求人に複数のタグを紐づける
    @OneToMany(mappedBy = "job")
    private List<JobTag> tags;


    // --------------------------------
    // Getter・Setter
    // --------------------------------

    // IDを取得する
    public Long getId() {
        return id;
    }

    // IDを設定する
    public void setId(Long id) {
        this.id = id;
    }

    // 求人タイトルを取得する
    public String getTitle() {
        return title;
    }

    // 求人タイトルを設定する
    public void setTitle(String title) {
        this.title = title;
    }

    // 会社名を取得する
    public String getCompany() {
        return company;
    }

    // 会社名を設定する
    public void setCompany(String company) {
        this.company = company;
    }

    // カテゴリーを取得する
    public String getCategory() {
        return category;
    }

    // カテゴリーを設定する
    public void setCategory(String category) {
        this.category = category;
    }

    // 雇用形態を取得する
    public String getType() {
        return type;
    }

    // 雇用形態を設定する
    public void setType(String type) {
        this.type = type;
    }

    // 最低給与を取得する
    public Integer getSalaryMin() {
        return salaryMin;
    }

    // 最低給与を設定する
    public void setSalaryMin(Integer salaryMin) {
        this.salaryMin = salaryMin;
    }

    // 最高給与を取得する
    public Integer getSalaryMax() {
        return salaryMax;
    }

    // 最高給与を設定する
    public void setSalaryMax(Integer salaryMax) {
        this.salaryMax = salaryMax;
    }

    // 勤務地を取得する
    public String getLocation() {
        return location;
    }

    // 勤務地を設定する
    public void setLocation(String location) {
        this.location = location;
    }

    // 必要な経験を取得する
    public String getExperience() {
        return experience;
    }

    // 必要な経験を設定する
    public void setExperience(String experience) {
        this.experience = experience;
    }

    // 必要な学歴を取得する
    public String getDegree() {
        return degree;
    }

    // 必要な学歴を設定する
    public void setDegree(String degree) {
        this.degree = degree;
    }

    // 求人の詳細説明を取得する
    public String getDescription() {
        return description;
    }

    // 求人の詳細説明を設定する
    public void setDescription(String description) {
        this.description = description;
    }

    // 仕事内容の一覧を取得する
    public List<JobResponsibility> getResponsibilities() {
        return responsibilities;
    }

    // 仕事内容の一覧を設定する
    public void setResponsibilities(List<JobResponsibility> responsibilities) {
        this.responsibilities = responsibilities;
    }

    // スキルの一覧を取得する
    public List<JobSkill> getSkills() {
        return skills;
    }

    // スキルの一覧を設定する
    public void setSkills(List<JobSkill> skills) {
        this.skills = skills;
    }

    // タグの一覧を取得する
    public List<JobTag> getTags() {
        return tags;
    }

    // タグの一覧を設定する
    public void setTags(List<JobTag> tags) {
        this.tags = tags;
    }
}
