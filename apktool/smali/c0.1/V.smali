.class public final Lc0/V;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lc0/V;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lc0/V;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lc0/V;->a:Lc0/V;

    return-void
.end method


# virtual methods
.method public final a(Landroid/graphics/Paint;I)V
    .locals 0

    invoke-static {p2}, Lc0/p;->A(I)Landroid/graphics/BlendMode;

    move-result-object p2

    invoke-static {p1, p2}, Lc0/a;->l(Landroid/graphics/Paint;Landroid/graphics/BlendMode;)V

    return-void
.end method
