.class public abstract Lu0/G;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LP0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, LE1/b;->b()LP0/c;

    move-result-object v0

    sput-object v0, Lu0/G;->a:LP0/c;

    return-void
.end method

.method public static final a(Lu0/D;)Lu0/f0;
    .locals 0

    iget-object p0, p0, Lu0/D;->l:Lv0/t;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    const-string p0, "LayoutNode should be attached to an owner"

    invoke-static {p0}, Ld1/r;->s(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method
