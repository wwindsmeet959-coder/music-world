.class public final Ln/p;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:Z

.field public final synthetic f:LD2/a;


# direct methods
.method public constructor <init>(LD2/a;Z)V
    .locals 0

    iput-boolean p2, p0, Ln/p;->e:Z

    iput-object p1, p0, Ln/p;->f:LD2/a;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lc0/M;

    iget-boolean v0, p0, Ln/p;->e:Z

    if-nez v0, :cond_0

    iget-object v0, p0, Ln/p;->f:LD2/a;

    invoke-interface {v0}, LD2/a;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1, v0}, Lc0/M;->e(Z)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
