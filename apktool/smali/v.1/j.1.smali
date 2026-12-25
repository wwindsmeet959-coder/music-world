.class public final Lv/j;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Lu/e;

.field public final synthetic f:I

.field public final synthetic g:F

.field public final synthetic h:LE2/t;

.field public final synthetic i:Lr/X;

.field public final synthetic j:LE2/s;

.field public final synthetic k:Z

.field public final synthetic l:F

.field public final synthetic m:LE2/u;

.field public final synthetic n:I

.field public final synthetic o:LE2/w;


# direct methods
.method public constructor <init>(Lu/e;IFLE2/t;Lr/X;LE2/s;ZFLE2/u;ILE2/w;)V
    .locals 0

    iput-object p1, p0, Lv/j;->e:Lu/e;

    iput p2, p0, Lv/j;->f:I

    iput p3, p0, Lv/j;->g:F

    iput-object p4, p0, Lv/j;->h:LE2/t;

    iput-object p5, p0, Lv/j;->i:Lr/X;

    iput-object p6, p0, Lv/j;->j:LE2/s;

    iput-boolean p7, p0, Lv/j;->k:Z

    iput p8, p0, Lv/j;->l:F

    iput-object p9, p0, Lv/j;->m:LE2/u;

    iput p10, p0, Lv/j;->n:I

    iput-object p11, p0, Lv/j;->o:LE2/w;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    check-cast p1, Lo/k;

    iget-object v0, p0, Lv/j;->e:Lu/e;

    iget v1, p0, Lv/j;->f:I

    invoke-static {v0, v1}, Lv/l;->a(Lu/e;I)Z

    move-result v2

    iget-object v3, p0, Lv/j;->j:LE2/s;

    const/4 v4, 0x0

    iget v5, p0, Lv/j;->n:I

    iget-boolean v6, p0, Lv/j;->k:Z

    if-nez v2, :cond_7

    const/4 v2, 0x0

    iget v7, p0, Lv/j;->g:F

    cmpl-float v2, v7, v2

    if-lez v2, :cond_0

    iget-object v2, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v2, v7}, LE1/b;->z(FF)F

    move-result v2

    goto :goto_0

    :cond_0
    iget-object v2, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v2}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-static {v2, v7}, LE1/b;->y(FF)F

    move-result v2

    :goto_0
    iget-object v7, p0, Lv/j;->h:LE2/t;

    iget v8, v7, LE2/t;->d:F

    sub-float/2addr v2, v8

    iget-object v8, p0, Lv/j;->i:Lr/X;

    invoke-interface {v8, v2}, Lr/X;->a(F)F

    move-result v8

    invoke-static {v0, v1}, Lv/l;->a(Lu/e;I)Z

    move-result v9

    if-eqz v9, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-static {v6, v0, v1, v5}, Lv/k;->i(ZLu/e;II)Z

    move-result v9

    if-nez v9, :cond_7

    cmpg-float v8, v2, v8

    if-nez v8, :cond_6

    iget v8, v7, LE2/t;->d:F

    add-float/2addr v8, v2

    iput v8, v7, LE2/t;->d:F

    iget v2, p0, Lv/j;->l:F

    if-eqz v6, :cond_2

    iget-object v7, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    cmpl-float v2, v7, v2

    if-lez v2, :cond_3

    invoke-virtual {p1}, Lo/k;->a()V

    goto :goto_1

    :cond_2
    iget-object v7, p1, Lo/k;->e:LJ/j0;

    invoke-virtual {v7}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    neg-float v2, v2

    cmpg-float v2, v7, v2

    if-gez v2, :cond_3

    invoke-virtual {p1}, Lo/k;->a()V

    :cond_3
    :goto_1
    iget-object v2, p0, Lv/j;->m:LE2/u;

    const/16 v7, 0x64

    const/4 v8, 0x2

    if-eqz v6, :cond_5

    iget v2, v2, LE2/u;->d:I

    if-lt v2, v8, :cond_7

    iget-object v2, v0, Lu/e;->a:Lu/w;

    invoke-virtual {v2}, Lu/w;->g()Lu/o;

    move-result-object v2

    iget-object v2, v2, Lu/o;->j:Ljava/lang/Object;

    invoke-static {v2}, Lr2/l;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lu/p;

    if-eqz v2, :cond_4

    iget v2, v2, Lu/p;->a:I

    goto :goto_2

    :cond_4
    move v2, v4

    :goto_2
    sub-int v2, v1, v2

    if-le v2, v7, :cond_7

    add-int/lit8 v2, v1, -0x64

    iget-object v7, v0, Lu/e;->a:Lu/w;

    invoke-virtual {v7, v2, v4}, Lu/w;->i(II)V

    goto :goto_3

    :cond_5
    iget v2, v2, LE2/u;->d:I

    if-lt v2, v8, :cond_7

    invoke-virtual {v0}, Lu/e;->b()I

    move-result v2

    sub-int/2addr v2, v1

    if-le v2, v7, :cond_7

    add-int/lit8 v2, v1, 0x64

    iget-object v7, v0, Lu/e;->a:Lu/w;

    invoke-virtual {v7, v2, v4}, Lu/w;->i(II)V

    goto :goto_3

    :cond_6
    invoke-virtual {p1}, Lo/k;->a()V

    iput-boolean v4, v3, LE2/s;->d:Z

    goto :goto_4

    :cond_7
    :goto_3
    invoke-static {v6, v0, v1, v5}, Lv/k;->i(ZLu/e;II)Z

    move-result v2

    if-eqz v2, :cond_8

    iget-object v0, v0, Lu/e;->a:Lu/w;

    invoke-virtual {v0, v1, v5}, Lu/w;->i(II)V

    iput-boolean v4, v3, LE2/s;->d:Z

    invoke-virtual {p1}, Lo/k;->a()V

    goto :goto_4

    :cond_8
    invoke-static {v0, v1}, Lv/l;->a(Lu/e;I)Z

    move-result p1

    if-nez p1, :cond_9

    :goto_4
    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1

    :cond_9
    invoke-virtual {v0, v1}, Lu/e;->a(I)F

    move-result p1

    invoke-static {p1}, LG2/a;->H(F)I

    move-result p1

    new-instance v0, Lv/i;

    iget-object v1, p0, Lv/j;->o:LE2/w;

    iget-object v1, v1, LE2/w;->d:Ljava/lang/Object;

    check-cast v1, Lo/m;

    invoke-direct {v0, p1, v1}, Lv/i;-><init>(ILo/m;)V

    throw v0
.end method
