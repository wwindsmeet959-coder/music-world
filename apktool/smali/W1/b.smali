.class public final LW1/b;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LI0/o;

.field public final b:LI0/o;

.field public final c:LI0/o;

.field public final d:LD0/J;

.field public final e:LD0/J;

.field public final f:LD0/J;

.field public final g:LD0/J;

.field public final h:LD0/J;

.field public final i:LD0/J;

.field public final j:LD0/J;

.field public final k:LD0/J;

.field public final l:LD0/J;


# direct methods
.method public constructor <init>(LI0/o;LI0/o;LI0/o;)V
    .locals 31

    move-object/from16 v0, p0

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v15, p1

    iput-object v15, v0, LW1/b;->a:LI0/o;

    move-object/from16 v14, p2

    iput-object v14, v0, LW1/b;->b:LI0/o;

    move-object/from16 v1, p3

    iput-object v1, v0, LW1/b;->c:LI0/o;

    const-wide/high16 v2, 0x4025000000000000L    # 10.5

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v19

    const-wide v2, 0x3ffb333333333333L    # 1.7

    invoke-static {v2, v3}, Lp3/l;->L(D)J

    move-result-wide v24

    sget-object v2, LI0/y;->i:LI0/y;

    new-instance v3, LD0/J;

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const v29, 0xffff59

    move-object/from16 v16, v3

    move-object/from16 v21, v2

    move-object/from16 v23, p3

    invoke-direct/range {v16 .. v29}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v3, v0, LW1/b;->d:LD0/J;

    const/16 v3, 0xb

    invoke-static {v3}, Lp3/l;->M(I)J

    move-result-wide v19

    const-wide v3, 0x3ff6666666666666L    # 1.4

    invoke-static {v3, v4}, Lp3/l;->L(D)J

    move-result-wide v24

    new-instance v3, LD0/J;

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const-wide/16 v17, 0x0

    const/16 v22, 0x0

    const v29, 0xffff59

    move-object/from16 v16, v3

    move-object/from16 v21, v2

    move-object/from16 v23, p3

    invoke-direct/range {v16 .. v29}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v3, v0, LW1/b;->e:LD0/J;

    const/16 v1, 0x2c

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v4

    const/16 v1, 0x2e

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    sget-object v16, LI0/y;->h:LI0/y;

    const-wide v1, -0x401ccccccccccccdL    # -0.6

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v11, LD0/J;

    const/4 v7, 0x0

    const/16 v17, 0x0

    const-wide/16 v2, 0x0

    const v18, 0xfdff59

    move-object v1, v11

    move-object/from16 v6, v16

    move-object/from16 v8, p1

    move-object/from16 v30, v11

    move/from16 v11, v17

    move/from16 v14, v18

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    move-object/from16 v1, v30

    iput-object v1, v0, LW1/b;->f:LD0/J;

    const/16 v1, 0x22

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v4

    const/16 v1, 0x25

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    const-wide v1, -0x402ccccccccccccdL    # -0.3

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v14, LD0/J;

    const/4 v7, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const v17, 0xfdff59

    move-object v1, v14

    move-object/from16 v6, v16

    move-object/from16 v8, p1

    move-object v15, v14

    move/from16 v14, v17

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->g:LD0/J;

    const/16 v1, 0x1b

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v4

    const/16 v1, 0x1f

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    const-wide v17, -0x4036666666666666L    # -0.2

    invoke-static/range {v17 .. v18}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v15, LD0/J;

    const/4 v7, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const v14, 0xfdff59

    move-object v1, v15

    move-object/from16 v6, v16

    move-object/from16 v8, p1

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->h:LD0/J;

    const/16 v1, 0x11

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v4

    const/16 v1, 0x16

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    sget-object v15, LI0/y;->j:LI0/y;

    invoke-static/range {v17 .. v18}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v14, LD0/J;

    const/4 v7, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const v17, 0xfdff59

    move-object v1, v14

    move-object v6, v15

    move-object/from16 v8, p2

    move-object/from16 p1, v15

    move-object v15, v14

    move/from16 v14, v17

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->i:LD0/J;

    const/16 v1, 0xe

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v4

    const/16 v1, 0x15

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    const-wide v17, -0x4046666666666666L    # -0.1

    invoke-static/range {v17 .. v18}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v15, LD0/J;

    const/4 v7, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const v14, 0xfdff59

    move-object v1, v15

    move-object/from16 v6, v16

    move-object/from16 v8, p2

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->j:LD0/J;

    const-wide/high16 v1, 0x4029000000000000L    # 12.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v4

    const/16 v15, 0x12

    invoke-static {v15}, Lp3/l;->M(I)J

    move-result-wide v12

    new-instance v14, LD0/J;

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const/4 v7, 0x0

    const v19, 0xfdffd9

    move-object v1, v14

    move-object/from16 v6, v16

    move-object/from16 v8, p2

    move-object v15, v14

    move/from16 v14, v19

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->k:LD0/J;

    const-wide/high16 v1, 0x402b000000000000L    # 13.5

    invoke-static {v1, v2}, Lp3/l;->L(D)J

    move-result-wide v4

    const/16 v1, 0x12

    invoke-static {v1}, Lp3/l;->M(I)J

    move-result-wide v12

    invoke-static/range {v17 .. v18}, Lp3/l;->L(D)J

    move-result-wide v9

    new-instance v15, LD0/J;

    const/4 v7, 0x0

    const/4 v11, 0x0

    const-wide/16 v2, 0x0

    const v14, 0xfdff59

    move-object v1, v15

    move-object/from16 v6, p1

    move-object/from16 v8, p2

    invoke-direct/range {v1 .. v14}, LD0/J;-><init>(JJLI0/y;LI0/s;LI0/l;JIJI)V

    iput-object v15, v0, LW1/b;->l:LD0/J;

    return-void
.end method


# virtual methods
.method public final a()LD0/J;
    .locals 1

    iget-object v0, p0, LW1/b;->j:LD0/J;

    return-object v0
.end method

.method public final b()LD0/J;
    .locals 1

    iget-object v0, p0, LW1/b;->k:LD0/J;

    return-object v0
.end method

.method public final c()LD0/J;
    .locals 1

    iget-object v0, p0, LW1/b;->h:LD0/J;

    return-object v0
.end method

.method public final d()LD0/J;
    .locals 1

    iget-object v0, p0, LW1/b;->e:LD0/J;

    return-object v0
.end method

.method public final e()LI0/l;
    .locals 1

    iget-object v0, p0, LW1/b;->b:LI0/o;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LW1/b;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LW1/b;

    iget-object v1, p1, LW1/b;->a:LI0/o;

    iget-object v3, p0, LW1/b;->a:LI0/o;

    invoke-virtual {v3, v1}, LI0/o;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, LW1/b;->b:LI0/o;

    iget-object v3, p1, LW1/b;->b:LI0/o;

    invoke-virtual {v1, v3}, LI0/o;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LW1/b;->c:LI0/o;

    iget-object p1, p1, LW1/b;->c:LI0/o;

    invoke-virtual {v1, p1}, LI0/o;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final hashCode()I
    .locals 3

    iget-object v0, p0, LW1/b;->a:LI0/o;

    iget-object v0, v0, LI0/o;->f:Ljava/util/List;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-object v2, p0, LW1/b;->b:LI0/o;

    iget-object v2, v2, LI0/o;->f:Ljava/util/List;

    invoke-static {v2, v0, v1}, LB/j;->c(Ljava/util/List;II)I

    move-result v0

    iget-object v1, p0, LW1/b;->c:LI0/o;

    iget-object v1, v1, LI0/o;->f:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ArTypography(serif="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LW1/b;->a:LI0/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sans="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LW1/b;->b:LI0/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", mono="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LW1/b;->c:LI0/o;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
