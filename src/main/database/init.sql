-- 채용사이트 초기 스키마 및 샘플 데이터

CREATE TABLE companies (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(120) NOT NULL,
    industry    VARCHAR(80),
    logo_url    VARCHAR(255),
    created_at  TIMESTAMPTZ NOT NULL DEFAULT NOW()
);

CREATE TABLE jobs (
    id           BIGSERIAL PRIMARY KEY,
    company_id   BIGINT NOT NULL REFERENCES companies(id) ON DELETE CASCADE,
    title        VARCHAR(200) NOT NULL,
    department   VARCHAR(80),
    location     VARCHAR(100) NOT NULL,
    employment   VARCHAR(30) NOT NULL DEFAULT '정규직',
    experience   VARCHAR(50),
    salary_range VARCHAR(80),
    description  TEXT,
    is_featured  BOOLEAN NOT NULL DEFAULT FALSE,
    posted_at    TIMESTAMPTZ NOT NULL DEFAULT NOW(),
    deadline     DATE
    deadline1     DATE
);

CREATE INDEX idx_jobs_featured ON jobs(is_featured) WHERE is_featured = TRUE;
CREATE INDEX idx_jobs_posted_at ON jobs(posted_at DESC);

INSERT INTO companies (name, industry, logo_url) VALUES
    ('HMM', '해운/물류', NULL),
    ('현대해상', '보험/금융', NULL),
    ('네이버', 'IT/인터넷', NULL),
    ('카카오', 'IT/인터넷', NULL),
    ('삼성전자', '제조/하드웨어', NULL),
    ('토스', '핀테크', NULL);

INSERT INTO jobs (company_id, title, department, location, employment, experience, salary_range, description, is_featured, deadline) VALUES
    (1, '해상 운항 사관', '해상운항', '부산', '정규직', '경력 3~7년', '면접 후 결정', '컨테이너선 운항 및 선박 관리', TRUE, CURRENT_DATE + 30),
    (1, '육상 물류 기획', '물류기획', '서울', '정규직', '경력 2~5년', '면접 후 결정', '글로벌 물류 네트워크 기획', TRUE, CURRENT_DATE + 45),
    (2, '백엔드 개발자 (Java/Spring)', 'IT개발팀', '서울 영등포', '정규직', '경력 3~7년', '면접 후 결정', '채용 플랫폼 및 핵심 서비스 API 개발', TRUE, CURRENT_DATE + 30),
    (3, '프론트엔드 개발자 (Vue)', '플랫폼개발', '성남 분당', '정규직', '경력 2~5년', '5,000만원~', '대규모 트래픽 웹 서비스 UI 개발', TRUE, CURRENT_DATE + 45),
    (4, '데이터 엔지니어', '데이터플랫폼', '제주', '정규직', '경력 4년 이상', '면접 후 결정', '데이터 파이프라인 및 DW 구축', TRUE, CURRENT_DATE + 21),
    (5, 'DevOps 엔지니어', '인프라', '서울 강남', '정규직', '경력 3~6년', '6,000만원~', 'Kubernetes 기반 CI/CD 운영', TRUE, CURRENT_DATE + 28);
