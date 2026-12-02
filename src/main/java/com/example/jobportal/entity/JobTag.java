
package com.example.jobportal.entity;

// JPAで使用するアノテーションをまとめてインポートする
import jakarta.persistence.*;

// このクラスをデータベースのテーブルと対応させる
@Entity

// データベース上のテーブル名を「job_tags」にする
@Table(name = "job_tags")
public class JobTag {

    // 主キー（レコードを識別するためのID）
    @Id

    // IDをデータベース側で自動採番する
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 複数のタグが1つの求人に紐づく関係を表す
    @ManyToOne

    // データベース上でJobテーブルのIDと紐づける列名
    @JoinColumn(name = "job_id")
    private Job job;

    // タグ名を保存するフィールド
    private String tag;

    // 引数なしのコンストラクタ
    // JPAがオブジェクトを生成するときに使用する
    public JobTag() {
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

    // Getter：タグ名を取得する
    public String getTag() {
        return tag;
    }

    // Setter：タグ名を設定する
    public void setTag(String tag) {
        this.tag = tag;
    }
}
