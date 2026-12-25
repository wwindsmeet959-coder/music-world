.class public final Lo/c;
.super Lw2/i;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic d:Lo/d;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lo/d;Ljava/lang/Object;Lu2/d;)V
    .locals 0

    iput-object p1, p0, Lo/c;->d:Lo/d;

    iput-object p2, p0, Lo/c;->e:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, Lw2/i;-><init>(ILu2/d;)V

    return-void
.end method


# virtual methods
.method public final create(Lu2/d;)Lu2/d;
    .locals 3

    new-instance v0, Lo/c;

    iget-object v1, p0, Lo/c;->d:Lo/d;

    iget-object v2, p0, Lo/c;->e:Ljava/lang/Object;

    invoke-direct {v0, v1, v2, p1}, Lo/c;-><init>(Lo/d;Ljava/lang/Object;Lu2/d;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu2/d;

    invoke-virtual {p0, p1}, Lo/c;->create(Lu2/d;)Lu2/d;

    move-result-object p1

    check-cast p1, Lo/c;

    sget-object v0, Lq2/y;->a:Lq2/y;

    invoke-virtual {p1, v0}, Lo/c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {p1}, Lq2/a;->e(Ljava/lang/Object;)V

    iget-object p1, p0, Lo/c;->d:Lo/d;

    invoke-static {p1}, Lo/d;->b(Lo/d;)V

    iget-object v0, p0, Lo/c;->e:Ljava/lang/Object;

    invoke-static {p1, v0}, Lo/d;->a(Lo/d;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    iget-object v1, p1, Lo/d;->c:Lo/m;

    iget-object v1, v1, Lo/m;->e:LJ/j0;

    invoke-virtual {v1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    iget-object p1, p1, Lo/d;->e:LJ/j0;

    invoke-virtual {p1, v0}, LJ/j0;->setValue(Ljava/lang/Object;)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
