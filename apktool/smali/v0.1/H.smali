.class public final Lv0/H;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv0/H;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/H;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lv0/H;->a:Lv0/H;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/View;)V
    .locals 0

    invoke-static {p1}, Landroidx/media3/session/k;->k(Landroid/view/View;)V

    return-void
.end method

.method public final b(Landroid/view/View;)V
    .locals 1

    sget-object v0, Lv0/G;->a:Lv0/G;

    sget-object v0, Lv0/G;->a:Lv0/G;

    sget-object v0, Lv0/G;->a:Lv0/G;

    invoke-static {p1, v0}, Landroidx/media3/session/k;->m(Landroid/view/View;Landroid/view/translation/ViewTranslationCallback;)V

    return-void
.end method
