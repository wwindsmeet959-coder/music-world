.class public final LF/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/A0;
.implements LF/s;
.implements Lp/a0;


# instance fields
.field public final d:Z

.field public final e:LF/F;

.field public final f:Z

.field public final g:F

.field public final h:LJ/c0;

.field public final i:LJ/c0;

.field public final j:Landroid/view/ViewGroup;

.field public k:LF/r;

.field public final l:LJ/j0;

.field public final m:LJ/j0;

.field public n:J

.field public o:I

.field public final p:LA/z;


# direct methods
.method public constructor <init>(ZFLJ/c0;LJ/c0;Landroid/view/ViewGroup;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LF/a;->d:Z

    new-instance v0, LF/F;

    new-instance v1, LF/v;

    const/4 v2, 0x0

    invoke-direct {v1, p4, v2}, LF/v;-><init>(LJ/c0;I)V

    invoke-direct {v0, v1, p1}, LF/F;-><init>(LD2/a;Z)V

    iput-object v0, p0, LF/a;->e:LF/F;

    iput-boolean p1, p0, LF/a;->f:Z

    iput p2, p0, LF/a;->g:F

    iput-object p3, p0, LF/a;->h:LJ/c0;

    iput-object p4, p0, LF/a;->i:LJ/c0;

    iput-object p5, p0, LF/a;->j:Landroid/view/ViewGroup;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p2

    iput-object p2, p0, LF/a;->l:LJ/j0;

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, LF/a;->m:LJ/j0;

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LF/a;->n:J

    const/4 p1, -0x1

    iput p1, p0, LF/a;->o:I

    new-instance p1, LA/z;

    const/4 p2, 0x5

    invoke-direct {p1, p2, p0}, LA/z;-><init>(ILjava/lang/Object;)V

    iput-object p1, p0, LF/a;->p:LA/z;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final b(Lu0/F;)V
    .locals 9

    iget-object v0, p1, Lu0/F;->d:Le0/b;

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    iput-wide v1, p0, LF/a;->n:J

    iget v1, p0, LF/a;->g:F

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v2

    iget-boolean v4, p0, LF/a;->f:Z

    invoke-static {p1, v4, v2, v3}, LF/q;->a(LP0/b;ZJ)F

    move-result v2

    invoke-static {v2}, LG2/a;->H(F)I

    move-result v2

    goto :goto_0

    :cond_0
    invoke-interface {v0, v1}, LP0/b;->S(F)I

    move-result v2

    :goto_0
    iput v2, p0, LF/a;->o:I

    iget-object v2, p0, LF/a;->h:LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lc0/u;

    iget-wide v6, v2, Lc0/u;->a:J

    iget-object v2, p0, LF/a;->i:LJ/c0;

    invoke-interface {v2}, LJ/X0;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF/h;

    iget v8, v2, LF/h;->d:F

    invoke-virtual {p1}, Lu0/F;->c()V

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v1

    iget-boolean v3, p0, LF/a;->d:Z

    invoke-static {p1, v3, v1, v2}, LF/q;->a(LP0/b;ZJ)F

    move-result v1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v1}, Lu0/F;->E(F)F

    move-result v1

    :goto_1
    iget-object v2, p0, LF/a;->e:LF/F;

    invoke-virtual {v2, p1, v1, v6, v7}, LF/F;->b(Lu0/F;FJ)V

    iget-object p1, v0, Le0/b;->e:LI0/h;

    invoke-virtual {p1}, LI0/h;->j()Lc0/r;

    move-result-object p1

    iget-object v1, p0, LF/a;->m:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    iget-object v1, p0, LF/a;->l:LJ/j0;

    invoke-virtual {v1}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF/u;

    if-eqz v1, :cond_2

    invoke-interface {v0}, Le0/d;->b()J

    move-result-wide v4

    move-object v3, v1

    invoke-virtual/range {v3 .. v8}, LF/u;->e(JJF)V

    invoke-static {p1}, Lc0/d;->a(Lc0/r;)Landroid/graphics/Canvas;

    move-result-object p1

    invoke-virtual {v1, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_2
    return-void
.end method

.method public final c()V
    .locals 5

    iget-object v0, p0, LF/a;->k:LF/r;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LF/a;->i0()V

    iget-object v1, v0, LF/r;->g:LA/A;

    iget-object v2, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF/u;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LF/u;->c()V

    iget-object v3, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LF/u;

    if-eqz v4, :cond_0

    iget-object v1, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF/s;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LF/r;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final d()V
    .locals 5

    iget-object v0, p0, LF/a;->k:LF/r;

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LF/a;->i0()V

    iget-object v1, v0, LF/r;->g:LA/A;

    iget-object v2, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LF/u;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, LF/u;->c()V

    iget-object v3, v1, LA/A;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3, p0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LF/u;

    if-eqz v4, :cond_0

    iget-object v1, v1, LA/A;->f:Ljava/lang/Object;

    check-cast v1, Ljava/util/LinkedHashMap;

    invoke-interface {v1, v4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LF/s;

    :cond_0
    invoke-interface {v3, p0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v0, LF/r;->f:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public final i0()V
    .locals 2

    iget-object v0, p0, LF/a;->l:LJ/j0;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    return-void
.end method
