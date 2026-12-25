.class Ll2/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/V;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll2/b;->d(Landroidx/lifecycle/Y;Landroid/content/Context;)Landroidx/lifecycle/X;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ll2/b;


# direct methods
.method public constructor <init>(Ll2/b;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Ll2/b$a;->b:Ll2/b;

    iput-object p2, p0, Ll2/b$a;->a:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Class;Lr1/c;)Landroidx/lifecycle/T;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Landroidx/lifecycle/T;",
            ">(",
            "Ljava/lang/Class<",
            "TT;>;",
            "Lr1/c;",
            ")TT;"
        }
    .end annotation

    new-instance p1, Ll2/f;

    invoke-direct {p1, p2}, Ll2/f;-><init>(Lr1/c;)V

    iget-object p2, p0, Ll2/b$a;->a:Landroid/content/Context;

    const-class v0, Ll2/b$b;

    invoke-static {p2, v0}, Lg2/b;->a(Landroid/content/Context;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ll2/b$b;

    check-cast p2, LT1/l;

    new-instance v0, LA/A;

    iget-object p2, p2, LT1/l;->b:LT1/l;

    const/16 v1, 0x8

    invoke-direct {v0, p2, v1}, LA/A;-><init>(LT1/l;I)V

    iput-object p1, v0, LA/A;->f:Ljava/lang/Object;

    iget-object p2, v0, LA/A;->f:Ljava/lang/Object;

    check-cast p2, Ll2/f;

    const-class v1, Ll2/f;

    invoke-static {p2, v1}, Ld1/L;->e(Ljava/lang/Object;Ljava/lang/Class;)V

    new-instance p2, LT1/i;

    iget-object v0, v0, LA/A;->e:Ljava/lang/Object;

    check-cast v0, LT1/l;

    invoke-direct {p2, v0}, LT1/i;-><init>(LT1/l;)V

    new-instance v0, Ll2/b$c;

    invoke-direct {v0, p2, p1}, Ll2/b$c;-><init>(Lh2/b;Ll2/f;)V

    return-object v0
.end method
