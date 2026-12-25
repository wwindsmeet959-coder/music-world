.class public final Lo0/g;
.super Lo0/h;
.source "SourceFile"


# instance fields
.field public final b:LV/p;

.field public final c:LN1/h;

.field public final d:Ll/n;

.field public e:Lu0/Z;

.field public f:Lo0/i;

.field public g:Z

.field public h:Z

.field public i:Z


# direct methods
.method public constructor <init>(LV/p;)V
    .locals 2

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lo0/h;-><init>(I)V

    iput-object p1, p0, Lo0/g;->b:LV/p;

    new-instance p1, LN1/h;

    const/4 v0, 0x7

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, LN1/h;-><init>(IZ)V

    const/4 v0, 0x2

    new-array v1, v0, [J

    iput-object v1, p1, LN1/h;->f:Ljava/lang/Object;

    iput-object p1, p0, Lo0/g;->c:LN1/h;

    new-instance p1, Ll/n;

    invoke-direct {p1, v0}, Ll/n;-><init>(I)V

    iput-object p1, p0, Lo0/g;->d:Ll/n;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lo0/g;->h:Z

    iput-boolean p1, p0, Lo0/g;->i:Z

    return-void
.end method


# virtual methods
.method public final a(Ll/n;Ls0/r;LA/A;Z)Z
    .locals 41

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    invoke-super/range {p0 .. p4}, Lo0/h;->a(Ll/n;Ls0/r;LA/A;Z)Z

    move-result v4

    iget-object v5, v0, Lo0/g;->b:LV/p;

    iget-boolean v6, v5, LV/p;->p:Z

    const/4 v7, 0x1

    if-nez v6, :cond_0

    return v7

    :cond_0
    const/4 v8, 0x0

    :goto_0
    if-eqz v5, :cond_8

    instance-of v10, v5, Lu0/k0;

    const/16 v11, 0x10

    if-eqz v10, :cond_1

    check-cast v5, Lu0/k0;

    invoke-static {v5, v11}, Lu0/f;->t(Lu0/m;I)Lu0/Z;

    move-result-object v5

    iput-object v5, v0, Lo0/g;->e:Lu0/Z;

    goto :goto_3

    :cond_1
    iget v10, v5, LV/p;->f:I

    and-int/2addr v10, v11

    if-eqz v10, :cond_7

    instance-of v10, v5, Lu0/n;

    if-eqz v10, :cond_7

    move-object v10, v5

    check-cast v10, Lu0/n;

    iget-object v10, v10, Lu0/n;->r:LV/p;

    const/4 v9, 0x0

    :goto_1
    if-eqz v10, :cond_6

    iget v12, v10, LV/p;->f:I

    and-int/2addr v12, v11

    if-eqz v12, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v7, :cond_2

    move-object v5, v10

    goto :goto_2

    :cond_2
    if-nez v8, :cond_3

    new-instance v8, LL/d;

    new-array v12, v11, [LV/p;

    invoke-direct {v8, v12}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {v8, v5}, LL/d;->c(Ljava/lang/Object;)V

    const/4 v5, 0x0

    :cond_4
    invoke-virtual {v8, v10}, LL/d;->c(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    iget-object v10, v10, LV/p;->i:LV/p;

    goto :goto_1

    :cond_6
    if-ne v9, v7, :cond_7

    goto :goto_0

    :cond_7
    :goto_3
    invoke-static {v8}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v5

    goto :goto_0

    :cond_8
    invoke-virtual/range {p1 .. p1}, Ll/n;->d()I

    move-result v5

    const/4 v8, 0x0

    :goto_4
    iget-object v10, v0, Lo0/g;->d:Ll/n;

    iget-object v11, v0, Lo0/g;->c:LN1/h;

    if-ge v8, v5, :cond_e

    invoke-virtual {v1, v8}, Ll/n;->a(I)J

    move-result-wide v12

    invoke-virtual {v1, v8}, Ll/n;->e(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lo0/s;

    invoke-virtual {v11, v12, v13}, LN1/h;->f(J)Z

    move-result v11

    if-eqz v11, :cond_d

    iget-wide v6, v14, Lo0/s;->g:J

    invoke-static {v6, v7}, Lb0/c;->f(J)Z

    move-result v11

    if-eqz v11, :cond_d

    move-object/from16 v16, v10

    iget-wide v9, v14, Lo0/s;->c:J

    invoke-static {v9, v10}, Lb0/c;->f(J)Z

    move-result v11

    if-eqz v11, :cond_d

    new-instance v11, Ljava/util/ArrayList;

    iget-object v15, v14, Lo0/s;->k:Ljava/util/ArrayList;

    sget-object v17, Lr2/t;->d:Lr2/t;

    if-nez v15, :cond_9

    move-object/from16 v15, v17

    :cond_9
    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v15

    invoke-direct {v11, v15}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v15, v14, Lo0/s;->k:Ljava/util/ArrayList;

    move/from16 v37, v5

    if-nez v15, :cond_a

    move-object/from16 v15, v17

    :cond_a
    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v5

    move/from16 v38, v4

    const/4 v4, 0x0

    :goto_5
    if-ge v4, v5, :cond_c

    invoke-interface {v15, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v17

    move/from16 v18, v5

    move-object/from16 v5, v17

    check-cast v5, Lo0/d;

    move-wide/from16 v39, v12

    iget-wide v12, v5, Lo0/d;->b:J

    invoke-static {v12, v13}, Lb0/c;->f(J)Z

    move-result v17

    if-eqz v17, :cond_b

    move-object/from16 v17, v15

    new-instance v15, Lo0/d;

    iget-object v3, v0, Lo0/g;->e:Lu0/Z;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v3, v2, v12, v13}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide v22

    iget-wide v12, v5, Lo0/d;->a:J

    move v3, v8

    move-wide/from16 v26, v9

    iget-wide v8, v5, Lo0/d;->c:J

    move-object/from16 v19, v15

    move-wide/from16 v20, v12

    move-wide/from16 v24, v8

    invoke-direct/range {v19 .. v25}, Lo0/d;-><init>(JJJ)V

    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_b
    move v3, v8

    move-wide/from16 v26, v9

    move-object/from16 v17, v15

    :goto_6
    add-int/lit8 v4, v4, 0x1

    move v8, v3

    move-object/from16 v15, v17

    move/from16 v5, v18

    move-wide/from16 v9, v26

    move-wide/from16 v12, v39

    move-object/from16 v3, p3

    goto :goto_5

    :cond_c
    move v3, v8

    move-wide/from16 v26, v9

    move-wide/from16 v39, v12

    iget-object v4, v0, Lo0/g;->e:Lu0/Z;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v4, v2, v6, v7}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide v28

    iget-object v4, v0, Lo0/g;->e:Lu0/Z;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    move-wide/from16 v5, v26

    invoke-virtual {v4, v2, v5, v6}, Lu0/Z;->d1(Ls0/r;J)J

    move-result-wide v22

    new-instance v4, Lo0/s;

    move-object/from16 v17, v4

    iget-wide v5, v14, Lo0/s;->j:J

    move-wide/from16 v33, v5

    iget-wide v5, v14, Lo0/s;->l:J

    move-wide/from16 v35, v5

    iget-wide v5, v14, Lo0/s;->a:J

    move-wide/from16 v18, v5

    iget-wide v5, v14, Lo0/s;->b:J

    move-wide/from16 v20, v5

    iget-boolean v5, v14, Lo0/s;->d:Z

    move/from16 v24, v5

    iget v5, v14, Lo0/s;->e:F

    move/from16 v25, v5

    iget-wide v5, v14, Lo0/s;->f:J

    move-wide/from16 v26, v5

    iget-boolean v5, v14, Lo0/s;->h:Z

    move/from16 v30, v5

    iget v5, v14, Lo0/s;->i:I

    move/from16 v31, v5

    move-object/from16 v32, v11

    invoke-direct/range {v17 .. v36}, Lo0/s;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    iget-object v5, v14, Lo0/s;->m:Lo0/c;

    iput-object v5, v4, Lo0/s;->m:Lo0/c;

    move-object/from16 v5, v16

    move-wide/from16 v6, v39

    invoke-virtual {v5, v6, v7, v4}, Ll/n;->b(JLjava/lang/Object;)V

    goto :goto_7

    :cond_d
    move/from16 v38, v4

    move/from16 v37, v5

    move v3, v8

    :goto_7
    add-int/lit8 v8, v3, 0x1

    move-object/from16 v3, p3

    move/from16 v5, v37

    move/from16 v4, v38

    const/4 v7, 0x1

    goto/16 :goto_4

    :cond_e
    move/from16 v38, v4

    move-object v5, v10

    invoke-virtual {v5}, Ll/n;->d()I

    move-result v2

    if-nez v2, :cond_f

    const/4 v2, 0x0

    iput v2, v11, LN1/h;->e:I

    iget-object v1, v0, Lo0/h;->a:LL/d;

    invoke-virtual {v1}, LL/d;->h()V

    const/4 v2, 0x1

    return v2

    :cond_f
    const/4 v2, 0x1

    iget v3, v11, LN1/h;->e:I

    sub-int/2addr v3, v2

    :goto_8
    const/4 v2, -0x1

    if-ge v2, v3, :cond_15

    iget-object v2, v11, LN1/h;->f:Ljava/lang/Object;

    check-cast v2, [J

    aget-wide v6, v2, v3

    iget-boolean v2, v1, Ll/n;->d:Z

    if-eqz v2, :cond_13

    iget v2, v1, Ll/n;->g:I

    iget-object v4, v1, Ll/n;->e:[J

    iget-object v8, v1, Ll/n;->f:[Ljava/lang/Object;

    const/4 v9, 0x0

    const/4 v10, 0x0

    :goto_9
    if-ge v10, v2, :cond_12

    aget-object v12, v8, v10

    sget-object v13, Ll/o;->a:Ljava/lang/Object;

    if-eq v12, v13, :cond_11

    if-eq v10, v9, :cond_10

    aget-wide v13, v4, v10

    aput-wide v13, v4, v9

    aput-object v12, v8, v9

    const/4 v12, 0x0

    aput-object v12, v8, v10

    goto :goto_a

    :cond_10
    const/4 v12, 0x0

    :goto_a
    add-int/lit8 v9, v9, 0x1

    goto :goto_b

    :cond_11
    const/4 v12, 0x0

    :goto_b
    add-int/lit8 v10, v10, 0x1

    goto :goto_9

    :cond_12
    const/4 v10, 0x0

    const/4 v12, 0x0

    iput-boolean v10, v1, Ll/n;->d:Z

    iput v9, v1, Ll/n;->g:I

    goto :goto_c

    :cond_13
    const/4 v12, 0x0

    :goto_c
    iget-object v2, v1, Ll/n;->e:[J

    iget v4, v1, Ll/n;->g:I

    invoke-static {v2, v4, v6, v7}, Lm/a;->b([JIJ)I

    move-result v2

    if-ltz v2, :cond_14

    goto :goto_d

    :cond_14
    invoke-virtual {v11, v3}, LN1/h;->k(I)V

    :goto_d
    add-int/lit8 v3, v3, -0x1

    goto :goto_8

    :cond_15
    const/4 v12, 0x0

    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ll/n;->d()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ll/n;->d()I

    move-result v2

    const/4 v3, 0x0

    :goto_e
    if-ge v3, v2, :cond_16

    invoke-virtual {v5, v3}, Ll/n;->e(I)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_e

    :cond_16
    new-instance v2, Lo0/i;

    move-object/from16 v3, p3

    invoke-direct {v2, v1, v3}, Lo0/i;-><init>(Ljava/util/List;LA/A;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_f
    if-ge v5, v4, :cond_18

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lo0/s;

    iget-wide v7, v7, Lo0/s;->a:J

    invoke-virtual {v3, v7, v8}, LA/A;->o(J)Z

    move-result v7

    if-eqz v7, :cond_17

    goto :goto_10

    :cond_17
    add-int/lit8 v5, v5, 0x1

    goto :goto_f

    :cond_18
    move-object v6, v12

    :goto_10
    check-cast v6, Lo0/s;

    const/4 v1, 0x3

    if-eqz v6, :cond_20

    iget-boolean v3, v6, Lo0/s;->d:Z

    if-nez p4, :cond_1a

    const/4 v4, 0x0

    iput-boolean v4, v0, Lo0/g;->h:Z

    :cond_19
    const/4 v6, 0x1

    goto :goto_11

    :cond_1a
    const/4 v4, 0x0

    iget-boolean v5, v0, Lo0/g;->h:Z

    if-nez v5, :cond_19

    if-nez v3, :cond_1b

    iget-boolean v5, v6, Lo0/s;->h:Z

    if-eqz v5, :cond_19

    :cond_1b
    iget-object v5, v0, Lo0/g;->e:Lu0/Z;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v7, v5, Ls0/Q;->f:J

    invoke-static {v6, v7, v8}, Lo0/q;->f(Lo0/s;J)Z

    move-result v5

    const/4 v6, 0x1

    xor-int/2addr v5, v6

    iput-boolean v5, v0, Lo0/g;->h:Z

    :goto_11
    iget-boolean v5, v0, Lo0/g;->h:Z

    iget-boolean v7, v0, Lo0/g;->g:Z

    const/4 v8, 0x5

    const/4 v9, 0x4

    if-eq v5, v7, :cond_1e

    iget v5, v2, Lo0/i;->c:I

    invoke-static {v5, v1}, Lo0/q;->d(II)Z

    move-result v5

    if-nez v5, :cond_1c

    iget v5, v2, Lo0/i;->c:I

    invoke-static {v5, v9}, Lo0/q;->d(II)Z

    move-result v5

    if-nez v5, :cond_1c

    iget v5, v2, Lo0/i;->c:I

    invoke-static {v5, v8}, Lo0/q;->d(II)Z

    move-result v5

    if-eqz v5, :cond_1e

    :cond_1c
    iget-boolean v3, v0, Lo0/g;->h:Z

    if-eqz v3, :cond_1d

    move v8, v9

    :cond_1d
    iput v8, v2, Lo0/i;->c:I

    goto :goto_12

    :cond_1e
    iget v5, v2, Lo0/i;->c:I

    invoke-static {v5, v9}, Lo0/q;->d(II)Z

    move-result v5

    if-eqz v5, :cond_1f

    iget-boolean v5, v0, Lo0/g;->g:Z

    if-eqz v5, :cond_1f

    iget-boolean v5, v0, Lo0/g;->i:Z

    if-nez v5, :cond_1f

    iput v1, v2, Lo0/i;->c:I

    goto :goto_12

    :cond_1f
    iget v5, v2, Lo0/i;->c:I

    invoke-static {v5, v8}, Lo0/q;->d(II)Z

    move-result v5

    if-eqz v5, :cond_21

    iget-boolean v5, v0, Lo0/g;->h:Z

    if-eqz v5, :cond_21

    if-eqz v3, :cond_21

    iput v1, v2, Lo0/i;->c:I

    goto :goto_12

    :cond_20
    const/4 v4, 0x0

    const/4 v6, 0x1

    :cond_21
    :goto_12
    if-nez v38, :cond_25

    iget v3, v2, Lo0/i;->c:I

    invoke-static {v3, v1}, Lo0/q;->d(II)Z

    move-result v1

    if-eqz v1, :cond_25

    iget-object v1, v0, Lo0/g;->f:Lo0/i;

    if-eqz v1, :cond_25

    iget-object v1, v1, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    iget-object v5, v2, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    if-eq v3, v7, :cond_22

    goto :goto_14

    :cond_22
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v3

    move v7, v4

    :goto_13
    if-ge v7, v3, :cond_24

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lo0/s;

    invoke-interface {v5, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lo0/s;

    iget-wide v10, v8, Lo0/s;->c:J

    iget-wide v8, v9, Lo0/s;->c:J

    invoke-static {v10, v11, v8, v9}, Lb0/c;->b(JJ)Z

    move-result v8

    if-nez v8, :cond_23

    goto :goto_14

    :cond_23
    add-int/lit8 v7, v7, 0x1

    goto :goto_13

    :cond_24
    move v7, v4

    goto :goto_15

    :cond_25
    :goto_14
    move v7, v6

    :goto_15
    iput-object v2, v0, Lo0/g;->f:Lo0/i;

    return v7
.end method

.method public final c(LA/A;)V
    .locals 13

    invoke-super {p0, p1}, Lo0/h;->c(LA/A;)V

    iget-object v0, p0, Lo0/g;->f:Lo0/i;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, p0, Lo0/g;->h:Z

    iput-boolean v1, p0, Lo0/g;->g:Z

    iget-object v1, v0, Lo0/i;->a:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_5

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo0/s;

    iget-boolean v6, v5, Lo0/s;->d:Z

    iget-wide v7, v5, Lo0/s;->a:J

    invoke-virtual {p1, v7, v8}, LA/A;->o(J)Z

    move-result v5

    iget-boolean v9, p0, Lo0/g;->h:Z

    if-nez v6, :cond_1

    if-eqz v5, :cond_2

    :cond_1
    if-nez v6, :cond_4

    if-nez v9, :cond_4

    :cond_2
    iget-object v5, p0, Lo0/g;->c:LN1/h;

    iget v6, v5, LN1/h;->e:I

    move v9, v3

    :goto_1
    if-ge v9, v6, :cond_4

    iget-object v10, v5, LN1/h;->f:Ljava/lang/Object;

    check-cast v10, [J

    aget-wide v11, v10, v9

    cmp-long v10, v7, v11

    if-nez v10, :cond_3

    invoke-virtual {v5, v9}, LN1/h;->k(I)V

    goto :goto_2

    :cond_3
    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_5
    iput-boolean v3, p0, Lo0/g;->h:Z

    iget p1, v0, Lo0/i;->c:I

    const/4 v0, 0x5

    invoke-static {p1, v0}, Lo0/q;->d(II)Z

    move-result p1

    iput-boolean p1, p0, Lo0/g;->i:Z

    return-void
.end method

.method public final f()V
    .locals 9

    iget-object v0, p0, Lo0/h;->a:LL/d;

    iget v1, v0, LL/d;->f:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-lez v1, :cond_1

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    move v4, v3

    :cond_0
    aget-object v5, v0, v4

    check-cast v5, Lo0/g;

    invoke-virtual {v5}, Lo0/g;->f()V

    add-int/2addr v4, v2

    if-lt v4, v1, :cond_0

    :cond_1
    const/4 v0, 0x0

    iget-object v1, p0, Lo0/g;->b:LV/p;

    move-object v4, v0

    :goto_0
    if-eqz v1, :cond_9

    instance-of v5, v1, Lu0/k0;

    if-eqz v5, :cond_2

    check-cast v1, Lu0/k0;

    invoke-interface {v1}, Lu0/k0;->f0()V

    goto :goto_3

    :cond_2
    iget v5, v1, LV/p;->f:I

    const/16 v6, 0x10

    and-int/2addr v5, v6

    if-eqz v5, :cond_8

    instance-of v5, v1, Lu0/n;

    if-eqz v5, :cond_8

    move-object v5, v1

    check-cast v5, Lu0/n;

    iget-object v5, v5, Lu0/n;->r:LV/p;

    move v7, v3

    :goto_1
    if-eqz v5, :cond_7

    iget v8, v5, LV/p;->f:I

    and-int/2addr v8, v6

    if-eqz v8, :cond_6

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v2, :cond_3

    move-object v1, v5

    goto :goto_2

    :cond_3
    if-nez v4, :cond_4

    new-instance v4, LL/d;

    new-array v8, v6, [LV/p;

    invoke-direct {v4, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v1, :cond_5

    invoke-virtual {v4, v1}, LL/d;->c(Ljava/lang/Object;)V

    move-object v1, v0

    :cond_5
    invoke-virtual {v4, v5}, LL/d;->c(Ljava/lang/Object;)V

    :cond_6
    :goto_2
    iget-object v5, v5, LV/p;->i:LV/p;

    goto :goto_1

    :cond_7
    if-ne v7, v2, :cond_8

    goto :goto_0

    :cond_8
    :goto_3
    invoke-static {v4}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v1

    goto :goto_0

    :cond_9
    return-void
.end method

.method public final g(LA/A;)Z
    .locals 14

    iget-object v0, p0, Lo0/g;->d:Ll/n;

    invoke-virtual {v0}, Ll/n;->d()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_0

    move v1, v3

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    const/4 v4, 0x0

    if-eqz v1, :cond_1

    :goto_1
    move v3, v2

    goto/16 :goto_6

    :cond_1
    iget-object v1, p0, Lo0/g;->b:LV/p;

    iget-boolean v5, v1, LV/p;->p:Z

    if-nez v5, :cond_2

    goto :goto_1

    :cond_2
    iget-object v5, p0, Lo0/g;->f:Lo0/i;

    invoke-static {v5}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v6, p0, Lo0/g;->e:Lu0/Z;

    invoke-static {v6}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v6, v6, Ls0/Q;->f:J

    move-object v8, v1

    move-object v9, v4

    :goto_2
    if-eqz v8, :cond_a

    instance-of v10, v8, Lu0/k0;

    if-eqz v10, :cond_3

    check-cast v8, Lu0/k0;

    sget-object v10, Lo0/j;->f:Lo0/j;

    invoke-interface {v8, v5, v10, v6, v7}, Lu0/k0;->t0(Lo0/i;Lo0/j;J)V

    goto :goto_5

    :cond_3
    iget v10, v8, LV/p;->f:I

    const/16 v11, 0x10

    and-int/2addr v10, v11

    if-eqz v10, :cond_9

    instance-of v10, v8, Lu0/n;

    if-eqz v10, :cond_9

    move-object v10, v8

    check-cast v10, Lu0/n;

    iget-object v10, v10, Lu0/n;->r:LV/p;

    move v12, v2

    :goto_3
    if-eqz v10, :cond_8

    iget v13, v10, LV/p;->f:I

    and-int/2addr v13, v11

    if-eqz v13, :cond_7

    add-int/lit8 v12, v12, 0x1

    if-ne v12, v3, :cond_4

    move-object v8, v10

    goto :goto_4

    :cond_4
    if-nez v9, :cond_5

    new-instance v9, LL/d;

    new-array v13, v11, [LV/p;

    invoke-direct {v9, v13}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v8, :cond_6

    invoke-virtual {v9, v8}, LL/d;->c(Ljava/lang/Object;)V

    move-object v8, v4

    :cond_6
    invoke-virtual {v9, v10}, LL/d;->c(Ljava/lang/Object;)V

    :cond_7
    :goto_4
    iget-object v10, v10, LV/p;->i:LV/p;

    goto :goto_3

    :cond_8
    if-ne v12, v3, :cond_9

    goto :goto_2

    :cond_9
    :goto_5
    invoke-static {v9}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v8

    goto :goto_2

    :cond_a
    iget-boolean v1, v1, LV/p;->p:Z

    if-eqz v1, :cond_c

    iget-object v1, p0, Lo0/h;->a:LL/d;

    iget v5, v1, LL/d;->f:I

    if-lez v5, :cond_c

    iget-object v1, v1, LL/d;->d:[Ljava/lang/Object;

    move v6, v2

    :cond_b
    aget-object v7, v1, v6

    check-cast v7, Lo0/g;

    invoke-virtual {v7, p1}, Lo0/g;->g(LA/A;)Z

    add-int/2addr v6, v3

    if-lt v6, v5, :cond_b

    :cond_c
    :goto_6
    invoke-virtual {p0, p1}, Lo0/g;->c(LA/A;)V

    iget p1, v0, Ll/n;->g:I

    iget-object v1, v0, Ll/n;->f:[Ljava/lang/Object;

    move v5, v2

    :goto_7
    if-ge v5, p1, :cond_d

    aput-object v4, v1, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_7

    :cond_d
    iput v2, v0, Ll/n;->g:I

    iput-boolean v2, v0, Ll/n;->d:Z

    iput-object v4, p0, Lo0/g;->e:Lu0/Z;

    return v3
.end method

.method public final h(LA/A;Z)Z
    .locals 13

    iget-object v0, p0, Lo0/g;->d:Ll/n;

    invoke-virtual {v0}, Ll/n;->d()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    if-eqz v0, :cond_1

    goto/16 :goto_9

    :cond_1
    iget-object v0, p0, Lo0/g;->b:LV/p;

    iget-boolean v3, v0, LV/p;->p:Z

    if-nez v3, :cond_2

    goto/16 :goto_9

    :cond_2
    iget-object v3, p0, Lo0/g;->f:Lo0/i;

    invoke-static {v3}, LE2/l;->b(Ljava/lang/Object;)V

    iget-object v4, p0, Lo0/g;->e:Lu0/Z;

    invoke-static {v4}, LE2/l;->b(Ljava/lang/Object;)V

    iget-wide v4, v4, Ls0/Q;->f:J

    const/4 v6, 0x0

    move-object v7, v0

    move-object v8, v6

    :goto_1
    const/16 v9, 0x10

    if-eqz v7, :cond_a

    instance-of v10, v7, Lu0/k0;

    if-eqz v10, :cond_3

    check-cast v7, Lu0/k0;

    sget-object v9, Lo0/j;->d:Lo0/j;

    invoke-interface {v7, v3, v9, v4, v5}, Lu0/k0;->t0(Lo0/i;Lo0/j;J)V

    goto :goto_4

    :cond_3
    iget v10, v7, LV/p;->f:I

    and-int/2addr v10, v9

    if-eqz v10, :cond_9

    instance-of v10, v7, Lu0/n;

    if-eqz v10, :cond_9

    move-object v10, v7

    check-cast v10, Lu0/n;

    iget-object v10, v10, Lu0/n;->r:LV/p;

    move v11, v1

    :goto_2
    if-eqz v10, :cond_8

    iget v12, v10, LV/p;->f:I

    and-int/2addr v12, v9

    if-eqz v12, :cond_7

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v2, :cond_4

    move-object v7, v10

    goto :goto_3

    :cond_4
    if-nez v8, :cond_5

    new-instance v8, LL/d;

    new-array v12, v9, [LV/p;

    invoke-direct {v8, v12}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_5
    if-eqz v7, :cond_6

    invoke-virtual {v8, v7}, LL/d;->c(Ljava/lang/Object;)V

    move-object v7, v6

    :cond_6
    invoke-virtual {v8, v10}, LL/d;->c(Ljava/lang/Object;)V

    :cond_7
    :goto_3
    iget-object v10, v10, LV/p;->i:LV/p;

    goto :goto_2

    :cond_8
    if-ne v11, v2, :cond_9

    goto :goto_1

    :cond_9
    :goto_4
    invoke-static {v8}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v7

    goto :goto_1

    :cond_a
    iget-boolean v7, v0, LV/p;->p:Z

    if-eqz v7, :cond_c

    iget-object v7, p0, Lo0/h;->a:LL/d;

    iget v8, v7, LL/d;->f:I

    if-lez v8, :cond_c

    iget-object v7, v7, LL/d;->d:[Ljava/lang/Object;

    move v10, v1

    :cond_b
    aget-object v11, v7, v10

    check-cast v11, Lo0/g;

    iget-object v12, p0, Lo0/g;->e:Lu0/Z;

    invoke-static {v12}, LE2/l;->b(Ljava/lang/Object;)V

    invoke-virtual {v11, p1, p2}, Lo0/g;->h(LA/A;Z)Z

    add-int/2addr v10, v2

    if-lt v10, v8, :cond_b

    :cond_c
    iget-boolean p1, v0, LV/p;->p:Z

    if-eqz p1, :cond_14

    move-object p1, v6

    :goto_5
    if-eqz v0, :cond_14

    instance-of p2, v0, Lu0/k0;

    if-eqz p2, :cond_d

    check-cast v0, Lu0/k0;

    sget-object p2, Lo0/j;->e:Lo0/j;

    invoke-interface {v0, v3, p2, v4, v5}, Lu0/k0;->t0(Lo0/i;Lo0/j;J)V

    goto :goto_8

    :cond_d
    iget p2, v0, LV/p;->f:I

    and-int/2addr p2, v9

    if-eqz p2, :cond_13

    instance-of p2, v0, Lu0/n;

    if-eqz p2, :cond_13

    move-object p2, v0

    check-cast p2, Lu0/n;

    iget-object p2, p2, Lu0/n;->r:LV/p;

    move v7, v1

    :goto_6
    if-eqz p2, :cond_12

    iget v8, p2, LV/p;->f:I

    and-int/2addr v8, v9

    if-eqz v8, :cond_11

    add-int/lit8 v7, v7, 0x1

    if-ne v7, v2, :cond_e

    move-object v0, p2

    goto :goto_7

    :cond_e
    if-nez p1, :cond_f

    new-instance p1, LL/d;

    new-array v8, v9, [LV/p;

    invoke-direct {p1, v8}, LL/d;-><init>([Ljava/lang/Object;)V

    :cond_f
    if-eqz v0, :cond_10

    invoke-virtual {p1, v0}, LL/d;->c(Ljava/lang/Object;)V

    move-object v0, v6

    :cond_10
    invoke-virtual {p1, p2}, LL/d;->c(Ljava/lang/Object;)V

    :cond_11
    :goto_7
    iget-object p2, p2, LV/p;->i:LV/p;

    goto :goto_6

    :cond_12
    if-ne v7, v2, :cond_13

    goto :goto_5

    :cond_13
    :goto_8
    invoke-static {p1}, Lu0/f;->f(LL/d;)LV/p;

    move-result-object v0

    goto :goto_5

    :cond_14
    move v1, v2

    :goto_9
    return v1
.end method

.method public final i(JLl/y;)V
    .locals 7

    iget-object v0, p0, Lo0/g;->c:LN1/h;

    invoke-virtual {v0, p1, p2}, LN1/h;->f(J)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {p3, p0}, Ll/y;->b(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_0

    goto :goto_2

    :cond_0
    iget v1, v0, LN1/h;->e:I

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    iget-object v4, v0, LN1/h;->f:Ljava/lang/Object;

    check-cast v4, [J

    aget-wide v5, v4, v3

    cmp-long v4, p1, v5

    if-nez v4, :cond_1

    invoke-virtual {v0, v3}, LN1/h;->k(I)V

    goto :goto_1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    iget-object v0, p0, Lo0/g;->d:Ll/n;

    invoke-virtual {v0, p1, p2}, Ll/n;->c(J)V

    :cond_3
    :goto_2
    iget-object v0, p0, Lo0/h;->a:LL/d;

    iget v1, v0, LL/d;->f:I

    if-lez v1, :cond_5

    iget-object v0, v0, LL/d;->d:[Ljava/lang/Object;

    :cond_4
    aget-object v3, v0, v2

    check-cast v3, Lo0/g;

    invoke-virtual {v3, p1, p2, p3}, Lo0/g;->i(JLl/y;)V

    add-int/lit8 v2, v2, 0x1

    if-lt v2, v1, :cond_4

    :cond_5
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Node(pointerInputFilter="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lo0/g;->b:LV/p;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", children="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lo0/h;->a:LL/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pointerIds="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lo0/g;->c:LN1/h;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
