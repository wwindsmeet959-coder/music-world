.class public final Lp/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:Lc0/p;

.field public final synthetic g:J

.field public final synthetic h:F

.field public final synthetic i:F

.field public final synthetic j:J

.field public final synthetic k:J

.field public final synthetic l:Le0/g;


# direct methods
.method public constructor <init>(ZLc0/p;JFFJJLe0/g;)V
    .locals 0

    iput-boolean p1, p0, Lp/s;->e:Z

    iput-object p2, p0, Lp/s;->f:Lc0/p;

    iput-wide p3, p0, Lp/s;->g:J

    iput p5, p0, Lp/s;->h:F

    iput p6, p0, Lp/s;->i:F

    iput-wide p7, p0, Lp/s;->j:J

    iput-wide p9, p0, Lp/s;->k:J

    iput-object p11, p0, Lp/s;->l:Le0/g;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    check-cast v2, Lu0/F;

    invoke-virtual {v2}, Lu0/F;->c()V

    iget-boolean v0, v1, Lp/s;->e:Z

    if-eqz v0, :cond_0

    const/4 v11, 0x0

    const/16 v12, 0xf6

    iget-object v3, v1, Lp/s;->f:Lc0/p;

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    iget-wide v8, v1, Lp/s;->g:J

    const/4 v10, 0x0

    invoke-static/range {v2 .. v12}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V

    goto/16 :goto_1

    :cond_0
    iget-wide v3, v1, Lp/s;->g:J

    invoke-static {v3, v4}, Lb0/a;->b(J)F

    move-result v0

    iget v5, v1, Lp/s;->h:F

    cmpg-float v0, v0, v5

    if-gez v0, :cond_1

    iget v8, v1, Lp/s;->i:F

    iget-object v0, v2, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v3

    invoke-static {v3, v4}, Lb0/f;->e(J)F

    move-result v3

    iget v4, v1, Lp/s;->i:F

    sub-float v9, v3, v4

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v5

    invoke-static {v5, v6}, Lb0/f;->b(J)F

    move-result v3

    sub-float v10, v3, v4

    iget-object v3, v1, Lp/s;->f:Lc0/p;

    iget-wide v12, v1, Lp/s;->g:J

    iget-object v14, v0, Le0/b;->e:LI0/h;

    invoke-virtual {v14}, LI0/h;->o()J

    move-result-wide v4

    invoke-virtual {v14}, LI0/h;->j()Lc0/r;

    move-result-object v0

    invoke-interface {v0}, Lc0/r;->n()V

    :try_start_0
    iget-object v0, v14, LI0/h;->e:Ljava/lang/Object;

    check-cast v0, LA/G;

    iget-object v0, v0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, LI0/h;

    invoke-virtual {v0}, LI0/h;->j()Lc0/r;

    move-result-object v6

    const/4 v11, 0x0

    move v7, v8

    invoke-interface/range {v6 .. v11}, Lc0/r;->i(FFFFI)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/16 v0, 0xf6

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    move-wide v15, v4

    move-wide v4, v6

    move-wide v6, v8

    move-wide v8, v12

    move v12, v0

    :try_start_1
    invoke-static/range {v2 .. v12}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-wide v2, v15

    invoke-static {v14, v2, v3}, Lm0/a;->j(LI0/h;J)V

    goto :goto_1

    :catchall_0
    move-exception v0

    move-wide v2, v15

    goto :goto_0

    :catchall_1
    move-exception v0

    move-wide v2, v4

    :goto_0
    invoke-static {v14, v2, v3}, Lm0/a;->j(LI0/h;J)V

    throw v0

    :cond_1
    invoke-static {v5, v3, v4}, Ld1/S;->s(FJ)J

    move-result-wide v8

    iget-object v11, v1, Lp/s;->l:Le0/g;

    const/16 v12, 0xd0

    iget-object v3, v1, Lp/s;->f:Lc0/p;

    iget-wide v4, v1, Lp/s;->j:J

    iget-wide v6, v1, Lp/s;->k:J

    const/4 v10, 0x0

    invoke-static/range {v2 .. v12}, Le0/d;->T(Le0/d;Lc0/p;JJJFLe0/c;I)V

    :goto_1
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0
.end method
