.class public final LZ/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LZ/b;


# static fields
.field public static final d:LZ/h;

.field public static final e:LP0/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LZ/h;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LZ/h;->d:LZ/h;

    new-instance v0, LP0/c;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v1}, LP0/c;-><init>(FF)V

    sput-object v0, LZ/h;->e:LP0/c;

    return-void
.end method


# virtual methods
.method public final a()LP0/b;
    .locals 1

    sget-object v0, LZ/h;->e:LP0/c;

    return-object v0
.end method

.method public final b()J
    .locals 2

    const-wide v0, 0x7fc000007fc00000L    # 2.247117487993712E307

    return-wide v0
.end method

.method public final getLayoutDirection()LP0/k;
    .locals 1

    sget-object v0, LP0/k;->d:LP0/k;

    return-object v0
.end method
