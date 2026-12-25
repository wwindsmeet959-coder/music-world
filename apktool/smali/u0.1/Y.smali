.class public final Lu0/Y;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/a;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lu0/Z;

.field public final synthetic g:LV/p;

.field public final synthetic h:Lu0/d;

.field public final synthetic i:J

.field public final synthetic j:Lu0/r;

.field public final synthetic k:Z

.field public final synthetic l:Z

.field public final synthetic m:F


# direct methods
.method public synthetic constructor <init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZFI)V
    .locals 0

    iput p10, p0, Lu0/Y;->e:I

    iput-object p1, p0, Lu0/Y;->f:Lu0/Z;

    iput-object p2, p0, Lu0/Y;->g:LV/p;

    iput-object p3, p0, Lu0/Y;->h:Lu0/d;

    iput-wide p4, p0, Lu0/Y;->i:J

    iput-object p6, p0, Lu0/Y;->j:Lu0/r;

    iput-boolean p7, p0, Lu0/Y;->k:Z

    iput-boolean p8, p0, Lu0/Y;->l:Z

    iput p9, p0, Lu0/Y;->m:F

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, Lu0/Y;->e:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, Lu0/Y;->h:Lu0/d;

    invoke-virtual {v1}, Lu0/d;->a()I

    move-result v1

    iget-object v2, v0, Lu0/Y;->g:LV/p;

    invoke-static {v2, v1}, Lu0/f;->e(Lu0/m;I)LV/p;

    move-result-object v4

    iget-object v8, v0, Lu0/Y;->j:Lu0/r;

    iget-boolean v9, v0, Lu0/Y;->k:Z

    iget-object v3, v0, Lu0/Y;->f:Lu0/Z;

    iget-object v5, v0, Lu0/Y;->h:Lu0/d;

    iget-wide v6, v0, Lu0/Y;->i:J

    iget-boolean v10, v0, Lu0/Y;->l:Z

    iget v11, v0, Lu0/Y;->m:F

    invoke-virtual/range {v3 .. v11}, Lu0/Z;->l1(LV/p;Lu0/d;JLu0/r;ZZF)V

    sget-object v1, Lq2/y;->a:Lq2/y;

    return-object v1

    :pswitch_0
    iget-object v1, v0, Lu0/Y;->h:Lu0/d;

    invoke-virtual {v1}, Lu0/d;->a()I

    move-result v1

    iget-object v2, v0, Lu0/Y;->g:LV/p;

    invoke-static {v2, v1}, Lu0/f;->e(Lu0/m;I)LV/p;

    move-result-object v1

    iget-boolean v14, v0, Lu0/Y;->l:Z

    iget-object v2, v0, Lu0/Y;->f:Lu0/Z;

    iget-object v6, v0, Lu0/Y;->h:Lu0/d;

    iget-wide v7, v0, Lu0/Y;->i:J

    iget-object v15, v0, Lu0/Y;->j:Lu0/r;

    iget-boolean v10, v0, Lu0/Y;->k:Z

    if-nez v1, :cond_0

    move-object v3, v6

    move-wide v4, v7

    move-object v6, v15

    move v7, v10

    move v8, v14

    invoke-virtual/range {v2 .. v8}, Lu0/Z;->a1(Lu0/d;JLu0/r;ZZ)V

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v13, Lu0/Y;

    iget v12, v0, Lu0/Y;->m:F

    const/16 v16, 0x0

    move-object v3, v13

    move-object v4, v2

    move-object v5, v1

    move-object v9, v15

    move v11, v14

    move v2, v12

    move-object v0, v13

    move/from16 v13, v16

    invoke-direct/range {v3 .. v13}, Lu0/Y;-><init>(Lu0/Z;LV/p;Lu0/d;JLu0/r;ZZFI)V

    invoke-virtual {v15, v1, v2, v14, v0}, Lu0/r;->g(LV/p;FZLD2/a;)V

    :goto_0
    sget-object v0, Lq2/y;->a:Lq2/y;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
