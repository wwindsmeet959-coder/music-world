.class public final Lo/b0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lo/n0;

.field public final b:LJ/j0;

.field public final synthetic c:Lo/h0;


# direct methods
.method public constructor <init>(Lo/h0;Lo/n0;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo/b0;->c:Lo/h0;

    iput-object p2, p0, Lo/b0;->a:Lo/n0;

    sget-object p1, LJ/W;->i:LJ/W;

    const/4 p2, 0x0

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/b0;->b:LJ/j0;

    return-void
.end method


# virtual methods
.method public final a(LD2/c;LD2/c;)Lo/a0;
    .locals 8

    iget-object v0, p0, Lo/b0;->b:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lo/a0;

    iget-object v2, p0, Lo/b0;->c:Lo/h0;

    if-nez v1, :cond_0

    new-instance v1, Lo/a0;

    new-instance v3, Lo/d0;

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v4

    invoke-interface {p2, v4}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Lo/h0;->c()Ljava/lang/Object;

    move-result-object v5

    invoke-interface {p2, v5}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    iget-object v6, p0, Lo/b0;->a:Lo/n0;

    iget-object v7, v6, Lo/n0;->a:LD2/c;

    invoke-interface {v7, v5}, LD2/c;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo/r;

    invoke-virtual {v5}, Lo/r;->d()V

    invoke-direct {v3, v2, v4, v5, v6}, Lo/d0;-><init>(Lo/h0;Ljava/lang/Object;Lo/r;Lo/n0;)V

    invoke-direct {v1, p0, v3, p1, p2}, Lo/a0;-><init>(Lo/b0;Lo/d0;LD2/c;LD2/c;)V

    invoke-virtual {v0, v1}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object v0, v2, Lo/h0;->i:LT/t;

    invoke-virtual {v0, v3}, LT/t;->add(Ljava/lang/Object;)Z

    :cond_0
    check-cast p2, LE2/m;

    iput-object p2, v1, Lo/a0;->f:LE2/m;

    check-cast p1, LE2/m;

    iput-object p1, v1, Lo/a0;->e:LE2/m;

    invoke-virtual {v2}, Lo/h0;->f()Lo/c0;

    move-result-object p1

    invoke-virtual {v1, p1}, Lo/a0;->a(Lo/c0;)V

    return-object v1
.end method
