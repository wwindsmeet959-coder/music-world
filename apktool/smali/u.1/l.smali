.class public final Lu/l;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lu/i;

.field public final b:Lv/y;

.field public final c:J

.field public final synthetic d:Z

.field public final synthetic e:Lv/y;

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:LV/c;

.field public final synthetic i:LV/h;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:I

.field public final synthetic m:J

.field public final synthetic n:Lu/w;


# direct methods
.method public constructor <init>(JZLu/i;Lv/y;IILV/c;LV/h;ZIIJLu/w;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p3, p0, Lu/l;->d:Z

    iput-object p5, p0, Lu/l;->e:Lv/y;

    iput p6, p0, Lu/l;->f:I

    iput p7, p0, Lu/l;->g:I

    iput-object p8, p0, Lu/l;->h:LV/c;

    iput-object p9, p0, Lu/l;->i:LV/h;

    iput-boolean p10, p0, Lu/l;->j:Z

    iput p11, p0, Lu/l;->k:I

    iput p12, p0, Lu/l;->l:I

    iput-wide p13, p0, Lu/l;->m:J

    iput-object p15, p0, Lu/l;->n:Lu/w;

    iput-object p4, p0, Lu/l;->a:Lu/i;

    iput-object p5, p0, Lu/l;->b:Lv/y;

    const p4, 0x7fffffff

    if-eqz p3, :cond_0

    invoke-static {p1, p2}, LP0/a;->h(J)I

    move-result p5

    goto :goto_0

    :cond_0
    move p5, p4

    :goto_0
    if-nez p3, :cond_1

    invoke-static {p1, p2}, LP0/a;->g(J)I

    move-result p4

    :cond_1
    const/4 p1, 0x5

    invoke-static {p5, p4, p1}, Lp3/l;->e(III)J

    move-result-wide p1

    iput-wide p1, p0, Lu/l;->c:J

    return-void
.end method


# virtual methods
.method public final a(IJ)Lu/p;
    .locals 20

    move-object/from16 v0, p0

    move/from16 v2, p1

    iget-object v1, v0, Lu/l;->a:Lu/i;

    invoke-virtual {v1, v2}, Lu/i;->d(I)Ljava/lang/Object;

    move-result-object v14

    invoke-virtual {v1, v2}, Lu/i;->b(I)Ljava/lang/Object;

    move-result-object v15

    iget-object v1, v0, Lu/l;->b:Lv/y;

    iget-object v3, v1, Lv/y;->g:Ljava/util/HashMap;

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/List;

    const/4 v5, 0x0

    if-eqz v4, :cond_0

    move-wide/from16 v11, p2

    move-object v3, v4

    goto :goto_1

    :cond_0
    iget-object v4, v1, Lv/y;->f:Lu/i;

    invoke-virtual {v4, v2}, Lu/i;->d(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v4, v2}, Lu/i;->b(I)Ljava/lang/Object;

    move-result-object v4

    iget-object v7, v1, Lv/y;->d:Lv/v;

    invoke-virtual {v7, v6, v2, v4}, Lv/v;->a(Ljava/lang/Object;ILjava/lang/Object;)LD2/e;

    move-result-object v4

    iget-object v1, v1, Lv/y;->e:Ls0/a0;

    invoke-interface {v1, v6, v4}, Ls0/a0;->m(Ljava/lang/Object;LD2/e;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6, v4}, Ljava/util/ArrayList;-><init>(I)V

    move v7, v5

    :goto_0
    if-ge v7, v4, :cond_1

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ls0/G;

    move-wide/from16 v11, p2

    invoke-interface {v8, v11, v12}, Ls0/G;->c(J)Ls0/Q;

    move-result-object v8

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    move-wide/from16 v11, p2

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v3, v1, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object v3, v6

    :goto_1
    iget v1, v0, Lu/l;->f:I

    add-int/lit8 v1, v1, -0x1

    if-ne v2, v1, :cond_2

    move/from16 v16, v5

    goto :goto_2

    :cond_2
    iget v1, v0, Lu/l;->g:I

    move/from16 v16, v1

    :goto_2
    new-instance v19, Lu/p;

    iget-object v1, v0, Lu/l;->e:Lv/y;

    iget-object v1, v1, Lv/y;->e:Ls0/a0;

    invoke-interface {v1}, Ls0/o;->getLayoutDirection()LP0/k;

    move-result-object v7

    iget-object v1, v0, Lu/l;->n:Lu/w;

    iget-object v1, v1, Lu/w;->n:Landroidx/compose/foundation/lazy/layout/a;

    iget-boolean v8, v0, Lu/l;->j:Z

    iget v9, v0, Lu/l;->k:I

    iget-boolean v4, v0, Lu/l;->d:Z

    iget-object v5, v0, Lu/l;->h:LV/c;

    iget-object v6, v0, Lu/l;->i:LV/h;

    iget v10, v0, Lu/l;->l:I

    move-object/from16 v17, v1

    iget-wide v1, v0, Lu/l;->m:J

    move-wide v12, v1

    move-object/from16 v1, v19

    move/from16 v2, p1

    move/from16 v11, v16

    move-object/from16 v16, v17

    move-wide/from16 v17, p2

    invoke-direct/range {v1 .. v18}, Lu/p;-><init>(ILjava/util/List;ZLV/c;LV/h;LP0/k;ZIIIJLjava/lang/Object;Ljava/lang/Object;Landroidx/compose/foundation/lazy/layout/a;J)V

    return-object v19
.end method
