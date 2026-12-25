.class public final Lv0/D0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lv0/D0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lv0/D0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lv0/D0;->a:Lv0/D0;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/RenderNode;)V
    .locals 0

    invoke-virtual {p1}, Landroid/view/RenderNode;->discardDisplayList()V

    return-void
.end method
