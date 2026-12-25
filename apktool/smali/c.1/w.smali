.class public final Lc/w;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lc/w;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc/w;->a:Lc/w;

    return-void
.end method


# virtual methods
.method public final a(LD2/c;LD2/c;LD2/a;LD2/a;)Landroid/window/OnBackInvokedCallback;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LD2/c;",
            "LD2/c;",
            "LD2/a;",
            "LD2/a;",
            ")",
            "Landroid/window/OnBackInvokedCallback;"
        }
    .end annotation

    const-string v0, "onBackStarted"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackProgressed"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackInvoked"

    invoke-static {v0, p3}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "onBackCancelled"

    invoke-static {v0, p4}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Lc/v;

    invoke-direct {v0, p1, p2, p3, p4}, Lc/v;-><init>(LD2/c;LD2/c;LD2/a;LD2/a;)V

    return-object v0
.end method
