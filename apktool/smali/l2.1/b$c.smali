.class final Ll2/b$c;
.super Landroidx/lifecycle/T;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ll2/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# instance fields
.field private final b:Lh2/b;

.field private final c:Ll2/f;


# direct methods
.method public constructor <init>(Lh2/b;Ll2/f;)V
    .locals 0

    invoke-direct {p0}, Landroidx/lifecycle/T;-><init>()V

    iput-object p1, p0, Ll2/b$c;->b:Lh2/b;

    iput-object p2, p0, Ll2/b$c;->c:Ll2/f;

    return-void
.end method


# virtual methods
.method public e()V
    .locals 2

    iget-object v0, p0, Ll2/b$c;->b:Lh2/b;

    const-class v1, Ll2/b$d;

    invoke-static {v0, v1}, Lf2/a;->a(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ll2/b$d;

    check-cast v0, LT1/i;

    iget-object v0, v0, LT1/i;->c:Lo2/c;

    invoke-interface {v0}, Lp2/a;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg2/a;

    check-cast v0, Lk2/e;

    invoke-virtual {v0}, Lk2/e;->a()V

    return-void
.end method

.method public f()Lh2/b;
    .locals 1

    iget-object v0, p0, Ll2/b$c;->b:Lh2/b;

    return-object v0
.end method

.method public g()Ll2/f;
    .locals 1

    iget-object v0, p0, Ll2/b$c;->c:Ll2/f;

    return-object v0
.end method
