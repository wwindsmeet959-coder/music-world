.class public final LW1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Z

.field public final b:J

.field public final c:J

.field public final d:J

.field public final e:J

.field public final f:J

.field public final g:J

.field public final h:J

.field public final i:J

.field public final j:J

.field public final k:J

.field public final l:J

.field public final m:J

.field public final n:J

.field public final o:J

.field public final p:J

.field public final q:J

.field public final r:J

.field public final s:J

.field public final t:J

.field public final u:J

.field public final v:J


# direct methods
.method public constructor <init>(ZJJJJJJJJJJJJJJJJJJJJJ)V
    .locals 3

    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move v1, p1

    iput-boolean v1, v0, LW1/a;->a:Z

    move-wide v1, p2

    iput-wide v1, v0, LW1/a;->b:J

    move-wide v1, p4

    iput-wide v1, v0, LW1/a;->c:J

    move-wide v1, p6

    iput-wide v1, v0, LW1/a;->d:J

    move-wide v1, p8

    iput-wide v1, v0, LW1/a;->e:J

    move-wide v1, p10

    iput-wide v1, v0, LW1/a;->f:J

    move-wide v1, p12

    iput-wide v1, v0, LW1/a;->g:J

    move-wide/from16 v1, p14

    iput-wide v1, v0, LW1/a;->h:J

    move-wide/from16 v1, p16

    iput-wide v1, v0, LW1/a;->i:J

    move-wide/from16 v1, p18

    iput-wide v1, v0, LW1/a;->j:J

    move-wide/from16 v1, p20

    iput-wide v1, v0, LW1/a;->k:J

    move-wide/from16 v1, p22

    iput-wide v1, v0, LW1/a;->l:J

    move-wide/from16 v1, p24

    iput-wide v1, v0, LW1/a;->m:J

    move-wide/from16 v1, p26

    iput-wide v1, v0, LW1/a;->n:J

    move-wide/from16 v1, p28

    iput-wide v1, v0, LW1/a;->o:J

    move-wide/from16 v1, p30

    iput-wide v1, v0, LW1/a;->p:J

    move-wide/from16 v1, p32

    iput-wide v1, v0, LW1/a;->q:J

    move-wide/from16 v1, p34

    iput-wide v1, v0, LW1/a;->r:J

    move-wide/from16 v1, p36

    iput-wide v1, v0, LW1/a;->s:J

    move-wide/from16 v1, p38

    iput-wide v1, v0, LW1/a;->t:J

    move-wide/from16 v1, p40

    iput-wide v1, v0, LW1/a;->u:J

    move-wide/from16 v1, p42

    iput-wide v1, v0, LW1/a;->v:J

    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    iget-wide v0, p0, LW1/a;->h:J

    return-wide v0
.end method

.method public final b()J
    .locals 2

    iget-wide v0, p0, LW1/a;->b:J

    return-wide v0
.end method

.method public final c()J
    .locals 2

    iget-wide v0, p0, LW1/a;->c:J

    return-wide v0
.end method

.method public final d()J
    .locals 2

    iget-wide v0, p0, LW1/a;->d:J

    return-wide v0
.end method

.method public final e()J
    .locals 2

    iget-wide v0, p0, LW1/a;->f:J

    return-wide v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LW1/a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LW1/a;

    iget-boolean v1, p1, LW1/a;->a:Z

    iget-boolean v3, p0, LW1/a;->a:Z

    if-eq v3, v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, LW1/a;->b:J

    iget-wide v5, p1, LW1/a;->b:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, LW1/a;->c:J

    iget-wide v5, p1, LW1/a;->c:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, LW1/a;->d:J

    iget-wide v5, p1, LW1/a;->d:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-wide v3, p0, LW1/a;->e:J

    iget-wide v5, p1, LW1/a;->e:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-wide v3, p0, LW1/a;->f:J

    iget-wide v5, p1, LW1/a;->f:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-wide v3, p0, LW1/a;->g:J

    iget-wide v5, p1, LW1/a;->g:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-wide v3, p0, LW1/a;->h:J

    iget-wide v5, p1, LW1/a;->h:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-wide v3, p0, LW1/a;->i:J

    iget-wide v5, p1, LW1/a;->i:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-wide v3, p0, LW1/a;->j:J

    iget-wide v5, p1, LW1/a;->j:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-wide v3, p0, LW1/a;->k:J

    iget-wide v5, p1, LW1/a;->k:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-wide v3, p0, LW1/a;->l:J

    iget-wide v5, p1, LW1/a;->l:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-wide v3, p0, LW1/a;->m:J

    iget-wide v5, p1, LW1/a;->m:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_e

    return v2

    :cond_e
    iget-wide v3, p0, LW1/a;->n:J

    iget-wide v5, p1, LW1/a;->n:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-wide v3, p0, LW1/a;->o:J

    iget-wide v5, p1, LW1/a;->o:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_10

    return v2

    :cond_10
    iget-wide v3, p0, LW1/a;->p:J

    iget-wide v5, p1, LW1/a;->p:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_11

    return v2

    :cond_11
    iget-wide v3, p0, LW1/a;->q:J

    iget-wide v5, p1, LW1/a;->q:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_12

    return v2

    :cond_12
    iget-wide v3, p0, LW1/a;->r:J

    iget-wide v5, p1, LW1/a;->r:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_13

    return v2

    :cond_13
    iget-wide v3, p0, LW1/a;->s:J

    iget-wide v5, p1, LW1/a;->s:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_14

    return v2

    :cond_14
    iget-wide v3, p0, LW1/a;->t:J

    iget-wide v5, p1, LW1/a;->t:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_15

    return v2

    :cond_15
    iget-wide v3, p0, LW1/a;->u:J

    iget-wide v5, p1, LW1/a;->u:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result v1

    if-nez v1, :cond_16

    return v2

    :cond_16
    iget-wide v3, p0, LW1/a;->v:J

    iget-wide v5, p1, LW1/a;->v:J

    invoke-static {v3, v4, v5, v6}, Lc0/u;->d(JJ)Z

    move-result p1

    if-nez p1, :cond_17

    return v2

    :cond_17
    return v0
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, LW1/a;->a:Z

    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-boolean v0, p0, LW1/a;->a:Z

    invoke-static {v0}, Ljava/lang/Boolean;->hashCode(Z)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    sget v2, Lc0/u;->i:I

    iget-wide v2, p0, LW1/a;->b:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->c:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->d:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->e:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->f:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->g:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->h:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->i:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->j:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->k:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->l:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->m:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->n:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->o:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->p:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->q:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->r:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->s:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->t:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v2, p0, LW1/a;->u:J

    invoke-static {v0, v2, v3, v1}, Lm0/a;->c(IJI)I

    move-result v0

    iget-wide v1, p0, LW1/a;->v:J

    invoke-static {v1, v2}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 24

    move-object/from16 v0, p0

    iget-wide v1, v0, LW1/a;->b:J

    invoke-static {v1, v2}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v1

    iget-wide v2, v0, LW1/a;->c:J

    invoke-static {v2, v3}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v2

    iget-wide v3, v0, LW1/a;->d:J

    invoke-static {v3, v4}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v3

    iget-wide v4, v0, LW1/a;->e:J

    invoke-static {v4, v5}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v4

    iget-wide v5, v0, LW1/a;->f:J

    invoke-static {v5, v6}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v5

    iget-wide v6, v0, LW1/a;->g:J

    invoke-static {v6, v7}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v6

    iget-wide v7, v0, LW1/a;->h:J

    invoke-static {v7, v8}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v7

    iget-wide v8, v0, LW1/a;->i:J

    invoke-static {v8, v9}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v8

    iget-wide v9, v0, LW1/a;->j:J

    invoke-static {v9, v10}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v9

    iget-wide v10, v0, LW1/a;->k:J

    invoke-static {v10, v11}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v10

    iget-wide v11, v0, LW1/a;->l:J

    invoke-static {v11, v12}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v11

    iget-wide v12, v0, LW1/a;->m:J

    invoke-static {v12, v13}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v12

    iget-wide v13, v0, LW1/a;->n:J

    invoke-static {v13, v14}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v13

    iget-wide v14, v0, LW1/a;->o:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v16, v14

    iget-wide v14, v0, LW1/a;->p:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v17, v14

    iget-wide v14, v0, LW1/a;->q:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v18, v14

    iget-wide v14, v0, LW1/a;->r:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v19, v14

    iget-wide v14, v0, LW1/a;->s:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v20, v14

    iget-wide v14, v0, LW1/a;->t:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v21, v14

    iget-wide v14, v0, LW1/a;->u:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    move-object/from16 v22, v14

    iget-wide v14, v0, LW1/a;->v:J

    invoke-static {v14, v15}, Lc0/u;->j(J)Ljava/lang/String;

    move-result-object v14

    new-instance v15, Ljava/lang/StringBuilder;

    move-object/from16 v23, v14

    const-string v14, "ArColors(isDark="

    invoke-direct {v15, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v14, v0, LW1/a;->a:Z

    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v14, ", ink="

    invoke-virtual {v15, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", ink2="

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", ink3="

    const-string v14, ", ink4="

    invoke-static {v15, v2, v1, v3, v14}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", line="

    const-string v2, ", lineStrong="

    invoke-static {v15, v4, v1, v5, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", accent="

    const-string v2, ", accentStrong="

    invoke-static {v15, v6, v1, v7, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", accentSoft="

    const-string v2, ", good="

    invoke-static {v15, v8, v1, v9, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", warn="

    const-string v2, ", bgTop="

    invoke-static {v15, v10, v1, v11, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", bgBottom="

    const-string v2, ", ambientA="

    invoke-static {v15, v12, v1, v13, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", ambientB="

    const-string v2, ", glassTop="

    move-object/from16 v3, v16

    move-object/from16 v4, v17

    invoke-static {v15, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", glassBottom="

    const-string v2, ", glassBorder="

    move-object/from16 v3, v18

    move-object/from16 v4, v19

    invoke-static {v15, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, ", glassSheen="

    const-string v2, ", scrim="

    move-object/from16 v3, v20

    move-object/from16 v4, v21

    invoke-static {v15, v3, v1, v4, v2}, Lm0/a;->l(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object/from16 v1, v22

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", field="

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v23

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v15, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v15}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    return-object v1
.end method
