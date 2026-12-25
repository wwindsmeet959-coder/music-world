.class public abstract LG/F;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LJ/Y0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LG/g;->l:LG/g;

    new-instance v1, LJ/Y0;

    invoke-direct {v1, v0}, LJ/p0;-><init>(LD2/a;)V

    sput-object v1, LG/F;->a:LJ/Y0;

    return-void
.end method

.method public static final a(Lx/d;)Lx/d;
    .locals 4

    const-wide/16 v0, 0x0

    double-to-float v0, v0

    new-instance v1, Lx/b;

    invoke-direct {v1, v0}, Lx/b;-><init>(F)V

    new-instance v2, Lx/b;

    invoke-direct {v2, v0}, Lx/b;-><init>(F)V

    const/4 v0, 0x3

    const/4 v3, 0x0

    invoke-static {p0, v3, v2, v1, v0}, Lx/d;->a(Lx/d;Lx/b;Lx/b;Lx/b;I)Lx/d;

    move-result-object p0

    return-object p0
.end method
