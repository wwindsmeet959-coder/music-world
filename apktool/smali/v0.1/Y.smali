.class public final Lv0/Y;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv0/Y;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/Y;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lv0/Y;->a:Lv0/Y;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/ViewConfiguration;)F
    .locals 0

    invoke-static {p1}, Landroidx/media3/datasource/e;->m(Landroid/view/ViewConfiguration;)I

    move-result p1

    int-to-float p1, p1

    return p1
.end method

.method public final b(Landroid/view/ViewConfiguration;)F
    .locals 0

    invoke-static {p1}, Landroidx/media3/datasource/e;->b(Landroid/view/ViewConfiguration;)I

    move-result p1

    int-to-float p1, p1

    return p1
.end method
