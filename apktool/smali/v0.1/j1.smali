.class public final Lv0/j1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/q;
.implements Landroidx/lifecycle/r;


# instance fields
.field public final d:Lv0/t;

.field public final e:LJ/u;

.field public f:Z

.field public g:Landroidx/lifecycle/N;

.field public h:LR/a;


# direct methods
.method public constructor <init>(Lv0/t;LJ/u;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lv0/j1;->d:Lv0/t;

    iput-object p2, p0, Lv0/j1;->e:LJ/u;

    sget-object p1, Lv0/d0;->a:LR/a;

    iput-object p1, p0, Lv0/j1;->h:LR/a;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-boolean v0, p0, Lv0/j1;->f:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, Lv0/j1;->f:Z

    iget-object v0, p0, Lv0/j1;->d:Lv0/t;

    invoke-virtual {v0}, Lv0/t;->getView()Landroid/view/View;

    move-result-object v0

    const v1, 0x7f070062

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    iget-object v0, p0, Lv0/j1;->g:Landroidx/lifecycle/N;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p0}, Landroidx/lifecycle/N;->i(Landroidx/lifecycle/s;)V

    :cond_0
    iget-object v0, p0, Lv0/j1;->e:LJ/u;

    invoke-virtual {v0}, LJ/u;->l()V

    return-void
.end method

.method public final d(LR/a;)V
    .locals 2

    new-instance v0, Lv/M;

    const/4 v1, 0x7

    invoke-direct {v0, p0, p1, v1}, Lv/M;-><init>(Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, p0, Lv0/j1;->d:Lv0/t;

    invoke-virtual {p1, v0}, Lv0/t;->setOnViewTreeOwnersAvailable(LD2/c;)V

    return-void
.end method

.method public final f(Landroidx/lifecycle/t;Landroidx/lifecycle/n;)V
    .locals 0

    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_0

    invoke-virtual {p0}, Lv0/j1;->a()V

    goto :goto_0

    :cond_0
    sget-object p1, Landroidx/lifecycle/n;->ON_CREATE:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_1

    iget-boolean p1, p0, Lv0/j1;->f:Z

    if-nez p1, :cond_1

    iget-object p1, p0, Lv0/j1;->h:LR/a;

    invoke-virtual {p0, p1}, Lv0/j1;->d(LR/a;)V

    :cond_1
    :goto_0
    return-void
.end method
