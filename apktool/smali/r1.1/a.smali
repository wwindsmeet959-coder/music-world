.class public final Lr1/a;
.super Lr1/c;
.source "SourceFile"


# static fields
.field public static final b:Lr1/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lr1/a;

    invoke-direct {v0}, Lr1/c;-><init>()V

    sput-object v0, Lr1/a;->b:Lr1/a;

    return-void
.end method


# virtual methods
.method public final a(Lr1/b;)Ljava/lang/Object;
    .locals 1

    const-string v0, "key"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const/4 p1, 0x0

    return-object p1
.end method
