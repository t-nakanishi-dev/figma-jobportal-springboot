
package com.example.jobportal.entity;

// JPAで使用するアノテーションをまとめてインポートする
import jakarta.persistence.*;

// このクラスをデータベースのテーブルと対応させる
@Entity

// データベース上のテーブル名を「job_skills」にする
@Table(name = "job_skills")
public class JobSkill {

    // 主キー（レコードを識別するためのID）
    @Id

    // IDをデータベース側で自動採番する
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 複数のスキルが1つの求人に紐づく関係を表す
    @ManyToOne

    // データベース上でJobテーブルのIDと紐づける列名
    @JoinColumn(name = "job_id")
    private Job job;

    // スキル名を保存するフィールド（例：Java、Spring Boot）
    private String skill;

    // 引数なしのコンストラクタ
    // JPAがオブジェクトを生成するときに使用する
    public JobSkill() {
    }

    // Getter：idの値を外部から取得するためのメソッド
    public Long getId() {
        return id;
    }

    // Setter：外部から受け取ったidの値をフィールドに設定する
    public void setId(Long id) {
        // this.id はクラスのフィールド
        // id はメソッドが受け取った引数
        this.id = id;
    }

    // Getter：紐づいているJobオブジェクトを取得する
    public Job getJob() {
        return job;
    }

    // Setter：Jobオブジェクトをフィールドに設定する
    public void setJob(Job job) {
        this.job = job;
    }

    // Getter：スキル名を取得する
    public String getSkill() {
        return skill;
    }

    // Setter：スキル名を設定する
    public void setSkill(String skill) {
        this.skill = skill;
    }
}
